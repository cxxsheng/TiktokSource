package kotlin.jvm.internal;

import X.InterfaceC520540KMv;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.campaign_impl.bridges.CampaignUploadImageMethod;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.model.UrlStruct;
import com.ss.android.ugc.aweme.poi.utils.LifeRateVideoStruct;
import com.ss.android.ugc.aweme.poi.utils.LifeVideoResponse;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS110S1300000_12 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS110S1300000_12 aLambdaS110S1300000_12, Object obj, Object obj2) {
        String videoId;
        LifeRateVideoStruct playInfo;
        LifeRateVideoStruct playInfo2;
        UrlStruct cover;
        String uri;
        LifeVideoResponse lifeVideoResponse = (LifeVideoResponse) obj2;
        if (((Boolean) obj).booleanValue()) {
            String mediaId = ((InterfaceC520540KMv) aLambdaS110S1300000_12.l3).getMediaId();
            String absolutePath = ((File) aLambdaS110S1300000_12.l1).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String str = "";
            PoiImageDownloadHelper.LJIIL(mediaId, absolutePath, "", (AVPublishInfo) aLambdaS110S1300000_12.l2, lifeVideoResponse);
            String absolutePath2 = ((File) aLambdaS110S1300000_12.l1).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            String mediaId2 = ((InterfaceC520540KMv) aLambdaS110S1300000_12.l3).getMediaId();
            if (lifeVideoResponse != null && (playInfo2 = lifeVideoResponse.getPlayInfo()) != null && (cover = playInfo2.getCover()) != null && (uri = cover.getUri()) != null) {
                str = uri;
            }
            String str2 = aLambdaS110S1300000_12.s0;
            if (lifeVideoResponse != null && (playInfo = lifeVideoResponse.getPlayInfo()) != null) {
                videoId = playInfo.getVideoId();
            } else {
                videoId = null;
            }
            PoiImageDownloadHelper.LJIIIZ(0, absolutePath2, "", mediaId2, str, str2, videoId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS110S1300000_12 aLambdaS110S1300000_12, Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upLoadImage ");
        sb.append(bool);
        sb.append(" , ");
        sb.append(obj2);
        campaignLogger.i("campaign.uploadImageX", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (obj2 != null) {
                ((Map) ((Ref.ObjectRef) aLambdaS110S1300000_12.l2).element).put("uri", obj2);
            }
            ((CampaignUploadImageMethod) aLambdaS110S1300000_12.l3).LIZ(aLambdaS110S1300000_12.s0, (Map) ((Ref.ObjectRef) aLambdaS110S1300000_12.l2).element, (XBridgeMethod.Callback) aLambdaS110S1300000_12.l1, obj2, true);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("uploadImage fail ");
            sb2.append(obj2);
            String strRelease = StringBuilderCache.release(sb2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("errorCode", -1);
            if (obj2 != null) {
                linkedHashMap.put("detailError", obj2);
            }
            ((CampaignUploadImageMethod) aLambdaS110S1300000_12.l3).onSuccess((XBridgeMethod.Callback) aLambdaS110S1300000_12.l1, linkedHashMap, strRelease);
            ((CampaignUploadImageMethod) aLambdaS110S1300000_12.l3).getClass();
            CampaignUploadImageMethod.LIZIZ(-1, (String) obj2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS110S1300000_12(CampaignUploadImageMethod campaignUploadImageMethod, CampaignUploadImageMethod campaignUploadImageMethod2, String str, Ref.ObjectRef<Map<String, Object>> objectRef, XBridgeMethod.Callback callback) {
        super(2);
        this.$t = callback;
        this.l3 = campaignUploadImageMethod;
        this.s0 = campaignUploadImageMethod2;
        this.l2 = str;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S1300000_12(InterfaceC520540KMv interfaceC520540KMv, File file, AVPublishInfo aVPublishInfo, String str, int i) {
        super(2);
        this.$t = i;
        this.l3 = interfaceC520540KMv;
        this.l1 = file;
        this.l2 = aVPublishInfo;
        this.s0 = str;
    }
}
