package kotlin.jvm.internal;

import X.C01H2;
import X.C04YG;
import X.C1288280jWJ;
import X.C913430Zli;
import X.C913440Zlj;
import X.C928750aAQ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter$handleUploadImageResponse$1;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.UploadBitmapException;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.NoSuchPaddingException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS9S2400000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S2400000_22 aLambdaS9S2400000_22, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        CrashlyticsWrapper.log("FollowingWatchLive", message);
        C928750aAQ.LIZLLL((Context) aLambdaS9S2400000_22.l3, (User) aLambdaS9S2400000_22.l5, (Bundle) aLambdaS9S2400000_22.l2, (LogPbBean) aLambdaS9S2400000_22.l4, aLambdaS9S2400000_22.s0, aLambdaS9S2400000_22.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S2400000_22 aLambdaS9S2400000_22, Object obj) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        long roomId;
        long streamId;
        String currentUserIdStr;
        C913430Zli c913430Zli;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<Room> room;
        Room value;
        long roomId2;
        long streamId2;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        C913440Zlj response = (C913440Zlj) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ImageFeatureReporter imageFeatureReporter = (ImageFeatureReporter) aLambdaS9S2400000_22.l5;
        String str = aLambdaS9S2400000_22.s1;
        Double d = (Double) aLambdaS9S2400000_22.l4;
        Map map = (Map) aLambdaS9S2400000_22.l2;
        String str2 = aLambdaS9S2400000_22.s0;
        List list = (List) aLambdaS9S2400000_22.l3;
        imageFeatureReporter.getClass();
        if (response.LIZJ()) {
            if (Intrinsics.areEqual(str, "porn_live_demo")) {
                String strLIZ = response.LIZ().LIZ();
                HashMap map2 = new HashMap();
                map2.put("image_uri", strLIZ);
                if (d != null) {
                    map2.put("prob", Double.valueOf(d.doubleValue()));
                }
                if (map != null && (!map.isEmpty())) {
                    map2.put("model_predict_label", map);
                }
                String json = GsonProtectorUtils.toJson(GsonHelper.get(), map2);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                String imageFeature = C1288280jWJ.LIZ(json);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null) {
                    roomId2 = value2.getRoomId();
                    streamId2 = value2.getStreamId();
                } else {
                    roomId2 = -1;
                    streamId2 = -1;
                }
                String currentUserIdStr2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                if (currentUserIdStr2 == null) {
                    currentUserIdStr2 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                int iLIZ = ImageFeatureReporter.LIZ();
                if (str2 == null) {
                    str2 = "";
                }
                Intrinsics.checkNotNullParameter(imageFeature, "imageFeature");
                c913430Zli = new C913430Zli(1001, iLIZ, imageFeature, 1, streamId2, roomId2, currentUserIdStr2, str2, CollectionsKt__CollectionsJVMKt.listOf(1001), null, 101);
            } else {
                if (Intrinsics.areEqual(str, "live_qr_code")) {
                    String strLIZ2 = response.LIZ().LIZ();
                    if (list != null) {
                        HashMap map3 = new HashMap();
                        map3.put("image_uri", strLIZ2);
                        map3.put("qr_code_message_infos", list);
                        String json2 = GsonProtectorUtils.toJson(GsonHelper.get(), map3);
                        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                        String imageFeature2 = C1288280jWJ.LIZ(json2);
                        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
                            roomId = value.getRoomId();
                            streamId = value.getStreamId();
                        } else {
                            roomId = -1;
                            streamId = -1;
                        }
                        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                            currentUserIdStr = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        int iLIZ2 = ImageFeatureReporter.LIZ();
                        if (str2 == null) {
                            str2 = "";
                        }
                        Intrinsics.checkNotNullParameter(imageFeature2, "imageFeature");
                        c913430Zli = new C913430Zli(1003, iLIZ2, imageFeature2, 1, streamId, roomId, currentUserIdStr, str2, CollectionsKt__CollectionsJVMKt.listOf(1003), null, 101);
                    }
                }
                return Observable.error(new UploadBitmapException("image feature request not be null", -1));
            }
            return imageFeatureReporter.LJFF(c913430Zli).doOnNext(new AConsumerS109S0100000_22((Function1) new ImageFeatureReporter$handleUploadImageResponse$1(imageFeatureReporter), 1)).onErrorResumeNext(new AFunctionS455S0100000_22(AFLambdaS380S0000000_22.get$arr$(17), 0));
        }
        return Observable.error(new UploadBitmapException("upload image failed", response.LIZIZ()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S2400000_22(Context context, User user, Bundle bundle, LogPbBean logPbBean, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = context;
        this.l5 = user;
        this.l2 = bundle;
        this.l4 = logPbBean;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS9S2400000_22(ImageFeatureReporter imageFeatureReporter, ImageFeatureReporter imageFeatureReporter2, String str, Double d, Map<String, Double> map, String str2, List<C01H2> list) {
        super(1);
        this.$t = list;
        this.l5 = imageFeatureReporter;
        this.s1 = imageFeatureReporter2;
        this.l4 = str;
        this.l2 = d;
        this.s0 = map;
        this.l3 = str2;
    }
}
