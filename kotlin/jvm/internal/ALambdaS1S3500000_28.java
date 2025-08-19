package kotlin.jvm.internal;

import X.C423330Gc4;
import X.InterfaceC1345220l09;
import X.RunnableC1345310l0I;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobMobHelper;
import com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS1S3500000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3500000_28 aLambdaS1S3500000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        final String str = aLambdaS1S3500000_28.s2;
        final RecordConfig recordConfig = (RecordConfig) aLambdaS1S3500000_28.l4;
        final String str2 = aLambdaS1S3500000_28.s1;
        final String str3 = aLambdaS1S3500000_28.s0;
        final StickerVideoConfig stickerVideoConfig = (StickerVideoConfig) aLambdaS1S3500000_28.l7;
        final FlashMobDetailCommonData flashMobDetailCommonData = (FlashMobDetailCommonData) aLambdaS1S3500000_28.l3;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS1S3500000_28.l6;
        final HashMap map = (HashMap) aLambdaS1S3500000_28.l5;
        execute.asyncServiceWithActivity(topActivity, str, new SimpleServiceLoadCallback() { // from class: X.0kog
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                String flashMobId;
                String flashMobTitle;
                boolean zIsFromPublishCard;
                Boolean boolIsMemeFlash;
                FlashMobInfoStruct flashMobInfoStruct;
                FlashMobInfoStruct flashMobInfoStruct2;
                Intrinsics.checkNotNullParameter(service, "service");
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                Activity topActivity2 = ActivityStack.getTopActivity();
                Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
                iRecordServiceRecordService.startRecord(topActivity2, recordConfig);
                String str4 = str2;
                String str5 = str3;
                String str6 = str;
                C1289670jYY.LIZIZ();
                InteractStickerStruct flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct();
                if (flashMobStickerStruct == null || (flashMobInfoStruct2 = flashMobStickerStruct.flashMobInfo) == null || (flashMobId = flashMobInfoStruct2.id) == null) {
                    FlashMobExtraData flashMobExtraData = stickerVideoConfig.getFlashMobExtraData();
                    if (flashMobExtraData != null) {
                        flashMobId = flashMobExtraData.getFlashMobId();
                    } else {
                        flashMobId = null;
                    }
                }
                InteractStickerStruct flashMobStickerStruct2 = stickerVideoConfig.getFlashMobStickerStruct();
                if (flashMobStickerStruct2 == null || (flashMobInfoStruct = flashMobStickerStruct2.flashMobInfo) == null || (flashMobTitle = flashMobInfoStruct.text) == null) {
                    FlashMobExtraData flashMobExtraData2 = stickerVideoConfig.getFlashMobExtraData();
                    if (flashMobExtraData2 != null) {
                        flashMobTitle = flashMobExtraData2.getFlashMobTitle();
                    } else {
                        flashMobTitle = null;
                    }
                }
                FlashMobDetailCommonData flashMobDetailCommonData2 = flashMobDetailCommonData;
                boolean zBooleanValue = false;
                if (flashMobDetailCommonData2 != null) {
                    zIsFromPublishCard = flashMobDetailCommonData2.isFromPublishCard();
                } else {
                    zIsFromPublishCard = false;
                }
                FlashMobDetailCommonData flashMobDetailCommonData3 = flashMobDetailCommonData;
                if (flashMobDetailCommonData3 != null && (boolIsMemeFlash = flashMobDetailCommonData3.isMemeFlash()) != null) {
                    zBooleanValue = boolIsMemeFlash.booleanValue();
                }
                FlashMobMobHelper.LIZJ(str4, str5, str6, flashMobId, flashMobTitle, zIsFromPublishCard, Boolean.valueOf(zBooleanValue), objectRef.element, map);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3500000_28 aLambdaS1S3500000_28, Object obj) {
        Aweme aweme = (Aweme) aLambdaS1S3500000_28.l3;
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC1345220l09 shootGuideService = FamiliarFeedService.INSTANCE.getShootGuideService();
            String aid = ((Aweme) aLambdaS1S3500000_28.l3).getAid();
            Intrinsics.checkNotNull(aid);
            final DuetWithMovieComposerHelper duetWithMovieComposerHelper = (DuetWithMovieComposerHelper) aLambdaS1S3500000_28.l7;
            final Aweme aweme2 = (Aweme) aLambdaS1S3500000_28.l3;
            final Activity activity = (Activity) aLambdaS1S3500000_28.l5;
            final String str = aLambdaS1S3500000_28.s0;
            final String str2 = aLambdaS1S3500000_28.s1;
            final String str3 = aLambdaS1S3500000_28.s2;
            final Challenge challenge = (Challenge) aLambdaS1S3500000_28.l4;
            final JSONObject jSONObject = (JSONObject) aLambdaS1S3500000_28.l6;
            shootGuideService.LIZ(aid, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper$goDuetWithMovie$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    boolean zBooleanValue = bool.booleanValue();
                    C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkIsAllowDuet: ");
                    sb.append(zBooleanValue);
                    ToolsLogUtil.i(c423330Gc4, "DuetWithMovieComposerHelper", StringBuilderCache.release(sb));
                    if (zBooleanValue) {
                        duetWithMovieComposerHelper.LJIIIIZZ(aweme2, jCurrentTimeMillis, 1);
                        duetWithMovieComposerHelper.LJI(aweme2, activity, str, str2, str3, challenge, jSONObject);
                    } else {
                        duetWithMovieComposerHelper.LJIIIIZZ(aweme2, jCurrentTimeMillis, 0);
                        DuetWithMovieComposerHelper duetWithMovieComposerHelper2 = duetWithMovieComposerHelper;
                        String string = activity.getString(R.string.__res_0x7f1126c1);
                        duetWithMovieComposerHelper2.getClass();
                        Worker.postMain(new RunnableC1345310l0I(0L, duetWithMovieComposerHelper2, string));
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            ToolsLogUtil.i(C423330Gc4.LIZIZ, "DuetWithMovieComposerHelper", "internalGoDuetWithMovie without permission check");
            ((DuetWithMovieComposerHelper) aLambdaS1S3500000_28.l7).LJI((Aweme) aLambdaS1S3500000_28.l3, (Activity) aLambdaS1S3500000_28.l5, aLambdaS1S3500000_28.s0, aLambdaS1S3500000_28.s1, aLambdaS1S3500000_28.s2, (Challenge) aLambdaS1S3500000_28.l4, (JSONObject) aLambdaS1S3500000_28.l6);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S3500000_28(String str, String str2, RecordConfig recordConfig, String str3, String str4, StickerVideoConfig stickerVideoConfig, FlashMobDetailCommonData flashMobDetailCommonData, Ref.ObjectRef<String> objectRef, HashMap<String, Object> map) {
        super(1);
        this.$t = map;
        this.s2 = str;
        this.l4 = str2;
        this.s1 = recordConfig;
        this.s0 = str3;
        this.l7 = str4;
        this.l3 = stickerVideoConfig;
        this.l6 = flashMobDetailCommonData;
        this.l5 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3500000_28(Aweme aweme, DuetWithMovieComposerHelper duetWithMovieComposerHelper, Activity activity, String str, String str2, String str3, Challenge challenge, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l3 = aweme;
        this.l7 = duetWithMovieComposerHelper;
        this.l5 = activity;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.l4 = challenge;
        this.l6 = jSONObject;
    }
}
