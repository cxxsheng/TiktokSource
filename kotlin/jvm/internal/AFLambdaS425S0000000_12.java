package kotlin.jvm.internal;

import X.AbstractC535470KsY;
import X.C0KJK;
import X.C0KNO;
import X.C0L4F;
import X.C1256270igg;
import X.C1530300pof;
import X.C420520GUd;
import X.C501180JeL;
import X.C502410JgK;
import X.InterfaceC524700KbB;
import X.InterfaceC568000M9j;
import Y.ACallableS6S1100000_12;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hamlet.impl.publisher.FinishModel;
import com.ss.android.ugc.aweme.hamlet.impl.publisher.HamletPublishTask;
import com.ss.android.ugc.aweme.hamlet.impl.publisher.ProgressModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishHelper;
import com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoPublishState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter$mobDraftEntranceActuallyShow$1;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.clonex.LogLevel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.UploadErr;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.teen.profile.editprofile.utils.UrlModelWrap;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.ReduceRecommendFilter;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public class AFLambdaS425S0000000_12 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(41);
    public final int $t;

    public static AFLambdaS425S0000000_12 get$arr$(int i) {
        AFLambdaS425S0000000_12 aFLambdaS425S0000000_12 = (AFLambdaS425S0000000_12) arr$.get(i);
        if (aFLambdaS425S0000000_12 != null) {
            return aFLambdaS425S0000000_12;
        }
        arr$.compareAndSet(i, null, new AFLambdaS425S0000000_12(i));
        return (AFLambdaS425S0000000_12) arr$.get(i);
    }

    public static final Object invoke$3(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        return obj;
    }

    public static final Object invoke$4(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        return obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS425S0000000_12(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((ImageEditBean) obj2, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((ImageEditBean) obj2, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((PublishModel) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Boolean.valueOf(ReduceRecommendFilter.LIZLLL((Aweme) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((ImageEditBean) obj2, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((ImageEditBean) obj2, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((ImageEditBean) obj2, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        HamletPublishTask hamletPublishTask = C0KJK.LIZ;
        if (hamletPublishTask != null) {
            hamletPublishTask.setProgressModel(new ProgressModel(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        HamletPublishTask hamletPublishTask = C0KJK.LIZIZ;
        if (hamletPublishTask != null) {
            hamletPublishTask.setProgressModel(new ProgressModel(iIntValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        loadServiceByUser.initService().init(11, "plus_entrance");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        IMLog iMLog = IMLog.LIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        String path1 = (String) obj;
        String path2 = (String) obj2;
        Intrinsics.checkNotNullParameter(path1, "path1");
        Intrinsics.checkNotNullParameter(path2, "path2");
        return new Pair(path1, path2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        PostAwemeAdapter$mobDraftEntranceActuallyShow$1.LIZ(loadServiceByUser.draftService());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        int position;
        UrlModelWrap urlModelWrap = (UrlModelWrap) obj;
        UrlModelWrap urlModelWrap2 = (UrlModelWrap) obj2;
        int position2 = 0;
        if (urlModelWrap != null) {
            position = urlModelWrap.getPosition();
        } else {
            position = 0;
        }
        if (urlModelWrap2 != null) {
            position2 = urlModelWrap2.getPosition();
        }
        return Integer.valueOf(position - position2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        CreationData creationData = (CreationData) obj;
        AlbumComposer composer = (AlbumComposer) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Creation creation = creationData.getCreation();
        if (creation != null) {
            creation.setAlbum(composer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        CreationData creationData = (CreationData) obj;
        FeatureConfig composer = (FeatureConfig) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(composer, "composer");
        creationData.setFeatureConfig(composer);
        Creation creation = creationData.getCreation();
        if (creation != null) {
            creation.setFeatureConfig(composer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        CreationData creationData = (CreationData) obj;
        FlowConfig composer = (FlowConfig) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(composer, "composer");
        creationData.setFlowConfig(composer);
        Creation creation = creationData.getCreation();
        if (creation != null) {
            creation.setFlowConfig(composer);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        String from = (String) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(from, "from");
        return Boolean.valueOf(Intrinsics.areEqual(from, "VideoTemplateRemoverRecover"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        return Integer.valueOf(ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((MyMediaModel) obj2).getDate()), Long.valueOf(((MyMediaModel) obj).getDate())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        List copyResult = (List) obj;
        Audio musicResult = (Audio) obj2;
        Intrinsics.checkNotNullParameter(copyResult, "copyResult");
        Intrinsics.checkNotNullParameter(musicResult, "musicResult");
        return TuplesKt.to(copyResult, musicResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        loadServiceByUser.initService().init(11, "plus_entrance");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        List pathList = (List) obj;
        String musicPath = (String) obj2;
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(musicPath, "musicPath");
        return TuplesKt.to(pathList, musicPath);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        View view = (View) obj;
        String str = (String) obj2;
        if (!TextUtils.isEmpty(str)) {
            InterfaceC524700KbB interfaceC524700KbB = C1256270igg.LIZJ.LIZIZ().LJFF;
            if (!(interfaceC524700KbB instanceof AbstractC535470KsY)) {
                interfaceC524700KbB = null;
            }
            AbstractC535470KsY abstractC535470KsY = (AbstractC535470KsY) interfaceC524700KbB;
            if (abstractC535470KsY != null) {
                if (str == null) {
                    Intrinsics.throwNpe();
                }
                abstractC535470KsY.LIZ(view, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        String k = (String) obj;
        PrefetchResult v = (PrefetchResult) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Prefetch 缓存过期移除，key: ");
        sb.append(k);
        C1530300pof.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        EndResult result = (EndResult) obj;
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        HamletPublishTask hamletPublishTask = C0KJK.LIZ;
        if (hamletPublishTask != null) {
            hamletPublishTask.setFinishModel(new FinishModel(result.toString()));
        }
        C0KJK.LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        EndResult result = (EndResult) obj;
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        HamletPublishTask hamletPublishTask = C0KJK.LIZIZ;
        if (hamletPublishTask != null) {
            hamletPublishTask.setFinishModel(new FinishModel(result.toString()));
        }
        C0KJK.LIZIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        int i;
        InterfaceC568000M9j interfaceC568000M9j = (InterfaceC568000M9j) obj;
        InterfaceC568000M9j interfaceC568000M9j2 = (InterfaceC568000M9j) obj2;
        if (interfaceC568000M9j.LIZJ() == interfaceC568000M9j2.LIZJ()) {
            i = 0;
        } else if (interfaceC568000M9j.LIZJ() < interfaceC568000M9j2.LIZJ()) {
            i = 1;
        } else {
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        List stickers = (List) obj;
        int[] stickerTypes = (int[]) obj2;
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        Intrinsics.checkNotNullParameter(stickerTypes, "stickerTypes");
        Iterator it = stickers.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ArraysKt___ArraysKt.contains(stickerTypes, ((C0KNO) it.next()).LIZ) ? 1 : 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        boolean z;
        Boolean copyResult = (Boolean) obj;
        UploadErr assetResult = (UploadErr) obj2;
        Intrinsics.checkNotNullParameter(copyResult, "copyResult");
        Intrinsics.checkNotNullParameter(assetResult, "assetResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadToCloudEntrance saveImageAndUploadToCloud --> save success? ");
        sb.append(copyResult.booleanValue());
        sb.append(", upload success? ");
        if (assetResult.getErrCode() == -1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        return TuplesKt.to(copyResult, assetResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        boolean z;
        Boolean copyResult = (Boolean) obj;
        UploadErr assetResult = (UploadErr) obj2;
        Intrinsics.checkNotNullParameter(copyResult, "copyResult");
        Intrinsics.checkNotNullParameter(assetResult, "assetResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadToCloudEntrance saveVideoAndUploadToCloud --> save success? ");
        sb.append(copyResult.booleanValue());
        sb.append(", upload success? ");
        if (assetResult.getErrCode() == -1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        return TuplesKt.to(copyResult, assetResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        StringBuilder sb = StringBuilderCache.get();
        String str = C420520GUd.LIZ;
        sb.append(C420520GUd.LIZ);
        sb.append("/IMG_shot.jpeg");
        Task.callInBackground(new ACallableS6S1100000_12((Bitmap) obj, StringBuilderCache.release(sb), 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        EndResult result = (EndResult) obj;
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        if (result instanceof C502410JgK) {
            FileUtils.LJIIIZ(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getNowComponentService().getMomentVideoDir(model.getCreationId()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        int i;
        LogLevel logLevel = (LogLevel) obj;
        String str = (String) obj2;
        if (logLevel == null) {
            i = -1;
        } else {
            i = C0L4F.LIZ[logLevel.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (str == null) {
                                str = "";
                            }
                            ALog.e("CloneX", str);
                        } else {
                            if (str == null) {
                                str = "";
                            }
                            ALog.e("CloneX", str);
                        }
                    } else {
                        if (str == null) {
                            str = "";
                        }
                        ALog.w("CloneX", str);
                    }
                } else {
                    if (str == null) {
                        str = "";
                    }
                    ALog.i("CloneX", str);
                }
            }
        } else {
            if (str == null) {
                str = "";
            }
            ALog.v("CloneX", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS425S0000000_12 aFLambdaS425S0000000_12, Object obj, Object obj2) {
        EndResult result = (EndResult) obj;
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        MiniAppVideoPublishResult publishResult = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).miniAppService().getPublishResult(result, model);
        if (publishResult != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on publish finish, publish result = ");
            sb.append(publishResult);
            BdpLogger.i("miniapp_video_process_VideoComposerHelperV2", StringBuilderCache.release(sb));
            VideoPublishHelper.INSTANCE.changePublishTaskState(publishResult.getCreationId(), new VideoPublishState.Finished(publishResult));
        }
        return Unit.INSTANCE;
    }
}
