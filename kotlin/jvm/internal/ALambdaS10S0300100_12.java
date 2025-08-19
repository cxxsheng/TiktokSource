package kotlin.jvm.internal;

import X.C0JX5;
import X.C1381260lwH;
import X.C406630FqE;
import X.C526200Kdb;
import X.InterfaceC526190Kda;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchFeaturesComponent;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SubtitleRecognitionComponent$detectFaceInfo$2$detectFaceObservable$2$1;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult;
import com.ss.android.ugc.gamora.editor.streamedit.StreamEditScene;
import com.ss.android.ugc.gamora.editor.streamedit.StreamEditViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes5.dex */
public class ALambdaS10S0300100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S0300100_12 aLambdaS10S0300100_12, Object obj) {
        int size;
        ((SubtitleRecognitionComponent) aLambdaS10S0300100_12.l2).k = new ArrayList<>((List) obj);
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S0300100_12.j3;
        ArrayList<FrameFaceResult> arrayList = ((SubtitleRecognitionComponent) aLambdaS10S0300100_12.l2).k;
        int size2 = 0;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        ArrayList arrayList2 = (ArrayList) ((Ref.ObjectRef) aLambdaS10S0300100_12.l0).element;
        if (arrayList2 != null) {
            size2 = arrayList2.size();
        }
        InfiniSubtitleMobKt.LJFF(size, size2, jCurrentTimeMillis);
        ((CountDownLatch) aLambdaS10S0300100_12.l1).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0300100_12 aLambdaS10S0300100_12, Object obj) {
        boolean z;
        C526200Kdb c526200Kdb = (C526200Kdb) obj;
        if (c526200Kdb.LIZIZ() == 0) {
            ((AlbumSearchTagModel) aLambdaS10S0300100_12.l0).setTagJson(c526200Kdb.LIZ());
            AlbumSearchFeaturesComponent albumSearchFeaturesComponent = (AlbumSearchFeaturesComponent) aLambdaS10S0300100_12.l2;
            InterfaceC526190Kda interfaceC526190Kda = (InterfaceC526190Kda) albumSearchFeaturesComponent.findReadyComponent(albumSearchFeaturesComponent, InterfaceC526190Kda.class);
            if (interfaceC526190Kda != null) {
                interfaceC526190Kda.Ji1();
            }
            C0JX5 c0jx5 = (C0JX5) aLambdaS10S0300100_12.l1;
            String itemId = ((AlbumSearchTagModel) aLambdaS10S0300100_12.l0).getItemId();
            String strLIZ = c526200Kdb.LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            c0jx5.monitorFetchVideoFeatures(itemId, "album_page", true ^ z, System.currentTimeMillis() - aLambdaS10S0300100_12.j3, 0, null);
        } else {
            ((C0JX5) aLambdaS10S0300100_12.l1).monitorFetchVideoFeatures(((AlbumSearchTagModel) aLambdaS10S0300100_12.l0).getItemId(), "album_page", false, System.currentTimeMillis() - aLambdaS10S0300100_12.j3, c526200Kdb.LIZIZ(), c526200Kdb.LIZJ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0300100_12 aLambdaS10S0300100_12, Object obj) {
        int size;
        ((SubtitleRecognitionComponent) aLambdaS10S0300100_12.l2).k = new ArrayList<>((List) obj);
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S0300100_12.j3;
        ArrayList<FrameFaceResult> arrayList = ((SubtitleRecognitionComponent) aLambdaS10S0300100_12.l2).k;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        InfiniSubtitleMobKt.LJFF(size, ((ArrayList) aLambdaS10S0300100_12.l1).size(), jCurrentTimeMillis);
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS10S0300100_12.l0, null, null, new SubtitleRecognitionComponent$detectFaceInfo$2$detectFaceObservable$2$1((SubtitleRecognitionComponent) aLambdaS10S0300100_12.l2, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS10S0300100_12 aLambdaS10S0300100_12, Object obj) {
        boolean z;
        String customLayout;
        CanvasExtra extra;
        CanvasExtra extra2;
        CanvasNewStyleConfig canvasNewStyleConfig = (CanvasNewStyleConfig) obj;
        StreamEditScene streamEditScene = (StreamEditScene) aLambdaS10S0300100_12.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newStyle use time=");
        sb.append(System.currentTimeMillis() - aLambdaS10S0300100_12.j3);
        sb.append(' ');
        sb.append(canvasNewStyleConfig);
        streamEditScene.LLJLIL(StringBuilderCache.release(sb));
        StreamEditScene streamEditScene2 = (StreamEditScene) aLambdaS10S0300100_12.l2;
        Intrinsics.checkNotNull(canvasNewStyleConfig);
        CanvasExtra canvasExtra = (CanvasExtra) aLambdaS10S0300100_12.l0;
        CanvasFilterParam canvasFilterParam = (CanvasFilterParam) aLambdaS10S0300100_12.l1;
        streamEditScene2.getClass();
        String animPath = canvasNewStyleConfig.getAnimPath();
        int canvasNewStyleCurrentIndex = 0;
        if (animPath != null && animPath.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        canvasExtra.setCanvasNewStyle(!z);
        C1381260lwH c1381260lwH = streamEditScene2.s;
        canvasExtra.getCanvasNewStyle();
        c1381260lwH.getClass();
        if (!canvasExtra.getCanvasNewStyle()) {
            streamEditScene2.LLJLIL("newStyle handleNewCanvasStyle2 countDown");
        } else {
            canvasExtra.setCanvasNewStyleNick(canvasNewStyleConfig.getCanvasNewStyleInputParam().getUserName());
            if (!VideoPublishEditModelExtKt.LJJLIIIJJI(streamEditScene2.LLJJIJIL())) {
                canvasExtra.setCanvasNewStyleCurrentIndex(canvasNewStyleConfig.getCurrentStyleIndex());
            }
            canvasExtra.setCanvasNewStyleTitle(canvasNewStyleConfig.getCanvasNewStyleInputParam().getAwMeTitle());
            canvasExtra.setCanvasNewStyleEffectId(canvasNewStyleConfig.getCanvasNewStyleInputParam().getEffectId());
            canvasFilterParam.setAnimPath(canvasNewStyleConfig.getAnimPath());
            String animationJson = canvasNewStyleConfig.getAnimationJson();
            CanvasVideoData canvasVideoData = streamEditScene2.LLJJIJIL().canvasVideoData;
            if (canvasVideoData != null && (extra2 = canvasVideoData.getExtra()) != null) {
                canvasNewStyleCurrentIndex = extra2.getCanvasNewStyleCurrentIndex();
            }
            CanvasVideoData canvasVideoData2 = streamEditScene2.LLJJIJIL().canvasVideoData;
            if (canvasVideoData2 != null && (extra = canvasVideoData2.getExtra()) != null) {
                customLayout = extra.getCustomLayout();
            } else {
                customLayout = null;
            }
            canvasFilterParam.setAnimJsonParam(C406630FqE.LIZ(canvasNewStyleCurrentIndex, animationJson, customLayout));
            canvasFilterParam.setAnimStartTime(canvasNewStyleConfig.getAnimStartTime());
            canvasFilterParam.setAnimEndTime(canvasNewStyleConfig.getAnimEndTime());
            ((StreamEditViewModel) streamEditScene2.b.getValue()).b.postValue(canvasNewStyleConfig);
            streamEditScene2.s.getClass();
            streamEditScene2.LLJLIL("newStyle handleNewCanvasStyle countDown");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS10S0300100_12) (LINE:84017159) kotlin.jvm.internal.ALambdaS10S0300100_12.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS10S0300100_12(SubtitleRecognitionComponent subtitleRecognitionComponent, SubtitleRecognitionComponent subtitleRecognitionComponent2, long j, Ref.ObjectRef<ArrayList<UtteranceWithWords>> objectRef, CountDownLatch countDownLatch) {
        Object obj;
        super(1);
        this.$t = countDownLatch;
        this.l2 = subtitleRecognitionComponent;
        this.j3 = subtitleRecognitionComponent2;
        this.l0 = obj;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0300100_12(AlbumSearchTagModel albumSearchTagModel, AlbumSearchFeaturesComponent albumSearchFeaturesComponent, C0JX5 c0jx5, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = albumSearchTagModel;
        this.l2 = albumSearchFeaturesComponent;
        this.l1 = c0jx5;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS10S0300100_12) (LINE:84148231) kotlin.jvm.internal.ALambdaS10S0300100_12.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS10S0300100_12(SubtitleRecognitionComponent subtitleRecognitionComponent, SubtitleRecognitionComponent subtitleRecognitionComponent2, long j, ArrayList<UtteranceWithWords> arrayList, CoroutineScope coroutineScope) {
        Object obj;
        super(1);
        this.$t = coroutineScope;
        this.l2 = subtitleRecognitionComponent;
        this.j3 = subtitleRecognitionComponent2;
        this.l1 = obj;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0300100_12(StreamEditScene streamEditScene, long j, CanvasExtra canvasExtra, CanvasFilterParam canvasFilterParam, int i) {
        super(1);
        this.$t = i;
        this.l2 = streamEditScene;
        this.j3 = j;
        this.l0 = canvasExtra;
        this.l1 = canvasFilterParam;
    }
}
