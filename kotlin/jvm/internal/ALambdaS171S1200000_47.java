package kotlin.jvm.internal;

import X.C19840112dA;
import X.C1C63;
import X.C2118908Bs;
import X.C2218291BlA;
import X.C2222271Bra;
import X.C2222321Brf;
import X.C2226501ByP;
import X.InterfaceC2213031Bcg;
import X.InterfaceC2222531Bs0;
import android.graphics.Rect;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper;
import com.bytedance.bdp.app.miniapp.business.security.ImageDetectionService;
import com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletPopup;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.domain.ReaderClient;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.LoadingReaderPage;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$FileInfo;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$FileType;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$Request;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.GetFileInfoEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.drawlevel.span.ImageSpan;
import com.dragon.reader.lib.parserlevel.model.line.LineType;
import com.dragon.reader.parser.normal.delegate.DrawLineInvokeProxy;
import com.minigame.merge.miniapp.business.route.RecommendMiniGameServiceImpl;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS171S1200000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(FragmentActivity fragmentActivity, VideoTranscodeHelper videoTranscodeHelper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.l2 = videoTranscodeHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(String str, BdpAppContext bdpAppContext, CpUploadService.UploadTask uploadTask, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bdpAppContext;
        this.l2 = uploadTask;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        ((RecommendMiniGameServiceImpl) aLambdaS171S1200000_47.l2).realRequest(aLambdaS171S1200000_47.s0, (C1C63) aLambdaS171S1200000_47.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        C2222271Bra c2222271Bra = ((ReaderClient) aLambdaS171S1200000_47.l2).LIZ;
        if (c2222271Bra != null) {
            c2222271Bra.LIZ(aLambdaS171S1200000_47.s0, new C2222321Brf(((Ref.IntRef) aLambdaS171S1200000_47.l1).element));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        return ((DrawLineInvokeProxy) aLambdaS171S1200000_47.l2).getTarget().getOriginalSize(aLambdaS171S1200000_47.s0, (ImageSpan) aLambdaS171S1200000_47.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        return ((DrawLineInvokeProxy) aLambdaS171S1200000_47.l2).getTarget().getTypeFace(aLambdaS171S1200000_47.s0, (LineType) aLambdaS171S1200000_47.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        CopyOnWriteArraySet<InterfaceC2213031Bcg> copyOnWriteArraySet = ((ByteCastSinkWrapper) aLambdaS171S1200000_47.l2).LJI.get(aLambdaS171S1200000_47.s0);
        if (copyOnWriteArraySet != null) {
            C2118908Bs c2118908Bs = (C2118908Bs) aLambdaS171S1200000_47.l1;
            Iterator<InterfaceC2213031Bcg> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().LIZ(c2118908Bs.LIZ());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        String str = null;
        if (!BulletSdk.INSTANCE.close(aLambdaS171S1200000_47.s0, "default_bid")) {
            String strLIZIZ = ((MiniAppBulletPopup) aLambdaS171S1200000_47.l2).LIZIZ();
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BulletSdk.close fail. schema=");
            C2226501ByP c2226501ByP = (C2226501ByP) aLambdaS171S1200000_47.l1;
            if (c2226501ByP != null) {
                str = c2226501ByP.LJIIJJI;
            }
            sb.append(str);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.e(strLIZIZ, objArr);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        List<GetFileInfoEntity$FileInfo> fileInfoList;
        GetFileInfoEntity$FileInfo getFileInfoEntity$FileInfo;
        if (ImageUtil.isImageFile(aLambdaS171S1200000_47.s0) && (fileInfoList = ((FileService) ((BdpAppContext) aLambdaS171S1200000_47.l1).getService(FileService.class)).getFileInfo(new GetFileInfoEntity$Request(aLambdaS171S1200000_47.s0, GetFileInfoEntity$FileType.FILE, "md5")).getFileInfoList()) != null && (getFileInfoEntity$FileInfo = (GetFileInfoEntity$FileInfo) CollectionsKt___CollectionsKt.firstOrNull((List) fileInfoList)) != null) {
            ImageDetectionService imageDetectionService = (ImageDetectionService) ((BdpAppContext) aLambdaS171S1200000_47.l1).getService(ImageDetectionService.class);
            String name = ((CpUploadService.UploadTask) aLambdaS171S1200000_47.l2).getName();
            String str = getFileInfoEntity$FileInfo.digest;
            if (str == null) {
                str = "";
            }
            imageDetectionService.uploadImageInfo(name, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        Lazy lazy = TranscodeLog.LIZ;
        TranscodeLog.LIZIZ((FragmentActivity) aLambdaS171S1200000_47.l1, "影视转码超时", new C19840112dA());
        VideoTranscodeHelper videoTranscodeHelper = (VideoTranscodeHelper) aLambdaS171S1200000_47.l2;
        ALambdaS221S1100000_47 aLambdaS221S1100000_47 = new ALambdaS221S1100000_47(videoTranscodeHelper, aLambdaS171S1200000_47.s0, 14);
        videoTranscodeHelper.getClass();
        VideoTranscodeHelper.LIZ(aLambdaS221S1100000_47);
        ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJ = true;
        ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJI = 4;
        if (((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJFF && Intrinsics.areEqual(((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJII, "play")) {
            ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJI = 5;
        }
        ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJFF = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS171S1200000_47 aLambdaS171S1200000_47) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Rect rect = new Rect();
        ((LoadingReaderPage) aLambdaS171S1200000_47.l2).getGlobalVisibleRect(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sensitive_word_detect", false);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.LoadingReaderPage$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        if (iWidth > 0 && iHeight > 0) {
            ((InterfaceC2222531Bs0) aLambdaS171S1200000_47.l1).LIZ(ReaderEventListener.ViewType.ErrPage, jCurrentTimeMillis, iWidth, iHeight, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        ((InterfaceC2222531Bs0) aLambdaS171S1200000_47.l1).LJII(aLambdaS171S1200000_47.s0, ((LoadingReaderPage) aLambdaS171S1200000_47.l2).getViewType(), ReaderEventListener.ViewState.ErrorPageShow, null, null, null, false, null, null, null);
        ((LoadingReaderPage) aLambdaS171S1200000_47.l2).h.setVisibility(4);
        ((LoadingReaderPage) aLambdaS171S1200000_47.l2).i.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        List<GetFileInfoEntity.FileInfo> fileInfoList;
        GetFileInfoEntity.FileInfo fileInfo;
        if (ImageUtil.isImageFile(aLambdaS171S1200000_47.s0) && (fileInfoList = ((com.bytedance.minigame.merge.appbase.service.protocol.file.FileService) ((BdpAppContext) aLambdaS171S1200000_47.l1).getService(com.bytedance.minigame.merge.appbase.service.protocol.file.FileService.class)).getFileInfo(new GetFileInfoEntity.Request(aLambdaS171S1200000_47.s0, GetFileInfoEntity.FileType.FILE, "md5")).getFileInfoList()) != null && (fileInfo = (GetFileInfoEntity.FileInfo) CollectionsKt___CollectionsKt.firstOrNull((List) fileInfoList)) != null) {
            ImageDetectionService imageDetectionService = (ImageDetectionService) ((BdpAppContext) aLambdaS171S1200000_47.l1).getService(ImageDetectionService.class);
            String name = ((CpUploadService.UploadTask) aLambdaS171S1200000_47.l2).getName();
            String str = fileInfo.digest;
            if (str == null) {
                str = "";
            }
            imageDetectionService.uploadImageInfo(name, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS171S1200000_47 aLambdaS171S1200000_47) {
        List<GetFileInfoEntity.FileInfo> fileInfoList;
        GetFileInfoEntity.FileInfo fileInfo;
        if (ImageUtil.isImageFile(aLambdaS171S1200000_47.s0) && (fileInfoList = ((com.bytedance.minigame.merge.appbase.service.protocol.file.FileService) ((BdpAppContext) aLambdaS171S1200000_47.l1).getService(com.bytedance.minigame.merge.appbase.service.protocol.file.FileService.class)).getFileInfo(new GetFileInfoEntity.Request(aLambdaS171S1200000_47.s0, GetFileInfoEntity.FileType.FILE, "md5")).getFileInfoList()) != null && (fileInfo = (GetFileInfoEntity.FileInfo) CollectionsKt___CollectionsKt.firstOrNull((List) fileInfoList)) != null) {
            ImageDetectionService imageDetectionService = (ImageDetectionService) ((BdpAppContext) aLambdaS171S1200000_47.l1).getService(ImageDetectionService.class);
            String name = ((CpUploadService.UploadTask) aLambdaS171S1200000_47.l2).getName();
            String str = fileInfo.digest;
            if (str == null) {
                str = "";
            }
            imageDetectionService.uploadImageInfo(name, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS171S1200000_47 aLambdaS171S1200000_47) throws JSONException {
        if (Intrinsics.areEqual(((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJII, "detail") && ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LIZIZ.length() > 0) {
            ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJI = 7;
        }
        ((JSONObject) aLambdaS171S1200000_47.l1).put("result", ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJFF ? 1 : 0);
        ((JSONObject) aLambdaS171S1200000_47.l1).put("error_code", ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJI);
        ((JSONObject) aLambdaS171S1200000_47.l1).put("timing", ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJIIIZ);
        ((JSONObject) aLambdaS171S1200000_47.l1).put("type", ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJII);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_video_transcode_result", (JSONObject) aLambdaS171S1200000_47.l1, "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper", "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper$handleVideoTranscode$5", "invoke", "()V", "0");
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        String str = aLambdaS171S1200000_47.s0;
        int i = ((VideoTranscodeHelper) aLambdaS171S1200000_47.l2).LJIILLIIL.LJI;
        c2218291BlA.getClass();
        C2218291BlA.LJIJI(i, 0, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(RecommendMiniGameServiceImpl recommendMiniGameServiceImpl, String str, C1C63 c1c63, int i) {
        super(0);
        this.$t = i;
        this.l2 = recommendMiniGameServiceImpl;
        this.s0 = str;
        this.l1 = c1c63;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(DrawLineInvokeProxy drawLineInvokeProxy, String str, ImageSpan imageSpan, int i) {
        super(0);
        this.$t = i;
        this.l2 = drawLineInvokeProxy;
        this.s0 = str;
        this.l1 = imageSpan;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(DrawLineInvokeProxy drawLineInvokeProxy, String str, LineType lineType, int i) {
        super(0);
        this.$t = i;
        this.l2 = drawLineInvokeProxy;
        this.s0 = str;
        this.l1 = lineType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(ByteCastSinkWrapper byteCastSinkWrapper, String str, C2118908Bs c2118908Bs, int i) {
        super(0);
        this.$t = i;
        this.l2 = byteCastSinkWrapper;
        this.s0 = str;
        this.l1 = c2118908Bs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(ReaderClient readerClient, String str, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l2 = readerClient;
        this.s0 = str;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(String str, MiniAppBulletPopup miniAppBulletPopup, C2226501ByP c2226501ByP, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = miniAppBulletPopup;
        this.l1 = c2226501ByP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(LoadingReaderPage loadingReaderPage, InterfaceC2222531Bs0 interfaceC2222531Bs0, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = loadingReaderPage;
        this.l1 = interfaceC2222531Bs0;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S1200000_47(VideoTranscodeHelper videoTranscodeHelper, JSONObject jSONObject, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = videoTranscodeHelper;
        this.l1 = jSONObject;
        this.s0 = str;
    }
}
