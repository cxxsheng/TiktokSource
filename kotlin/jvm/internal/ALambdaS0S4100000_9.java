package kotlin.jvm.internal;

import X.C0GHI;
import X.C0GU1;
import X.C1G59;
import X.C2268221DjV;
import X.C2316521FfD;
import X.C2316901Ffp;
import X.C422550Gao;
import X.InterfaceC744940T3x;
import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.shortvideo.STSAuthConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadCustomizedPropConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.AddCustomizedEffectResponse;
import com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS0S4100000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4100000_9 aLambdaS0S4100000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.draftService().updateImage(aLambdaS0S4100000_9.s0, aLambdaS0S4100000_9.s2, aLambdaS0S4100000_9.s3, aLambdaS0S4100000_9.s1, (Function1) aLambdaS0S4100000_9.l4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S4100000_9 aLambdaS0S4100000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        String str = (String) ((Ref.ObjectRef) aLambdaS0S4100000_9.l4).element;
        String str2 = "fast_cross_trigger";
        if (str == null) {
            str = "fast_cross_trigger";
        }
        bizData.setShootWay(str);
        String str3 = aLambdaS0S4100000_9.s1;
        if (str3 != null) {
            str2 = str3;
        }
        bizData.setEnterFrom(str2);
        bizData.setCreationId(aLambdaS0S4100000_9.s0);
        final String str4 = aLambdaS0S4100000_9.s3;
        final String str5 = aLambdaS0S4100000_9.s2;
        bizData.mainShoot(new Function1<MainShootBizData, Unit>() { // from class: com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper$recordWithMusic$creation$1$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MainShootBizData mainShootBizData) {
                MainShootBizData mainShoot = mainShootBizData;
                Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
                mainShoot.setPlusIconType(str4);
                mainShoot.setGroupId(str5);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4100000_9 aLambdaS0S4100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLZ((CreationData) aLambdaS0S4100000_9.l4) ? 1 : 0);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S4100000_9.l4).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S4100000_9.l4));
        String str = aLambdaS0S4100000_9.s0;
        if (str == null) {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        String str2 = aLambdaS0S4100000_9.s1;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("template_id", str2);
        String str4 = aLambdaS0S4100000_9.s2;
        if (str4 == null) {
            str4 = "";
        }
        creativeMobEvent.appendParam("template_name", str4);
        String str5 = aLambdaS0S4100000_9.s3;
        if (str5 != null) {
            str3 = str5;
        }
        creativeMobEvent.appendParam("template_type", str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S4100000_9 aLambdaS0S4100000_9, Object obj) {
        String groupIdForMob;
        String groupIdForMob2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", "xingtu_anchor");
        creativeMobEvent.appendParam("retouch_id", aLambdaS0S4100000_9.s3);
        Aweme aweme = (Aweme) aLambdaS0S4100000_9.l4;
        String str = "";
        if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        creativeMobEvent.appendParam("group_id", groupIdForMob);
        Aweme aweme2 = (Aweme) aLambdaS0S4100000_9.l4;
        if (aweme2 != null && (groupIdForMob2 = aweme2.getGroupIdForMob()) != null) {
            str = groupIdForMob2;
        }
        creativeMobEvent.appendParam("last_group_id", str);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S4100000_9.s1);
        creativeMobEvent.appendParam("group_id", aLambdaS0S4100000_9.s2);
        creativeMobEvent.appendParam("from_group_id", aLambdaS0S4100000_9.s2);
        creativeMobEvent.appendParam("creation_id", aLambdaS0S4100000_9.s0);
        creativeMobEvent.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S4100000_9 aLambdaS0S4100000_9, Object obj) throws NumberFormatException {
        STSAuthConfig sTSAuthConfigLJJLIIIJLJLI;
        UploadCustomizedPropConfig uploadCustomizedPropConfig;
        UploadAuthKeyConfig config = (UploadAuthKeyConfig) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        UploadCustomizedPropConfig uploadCustomizedPropConfig2 = config.k;
        if (uploadCustomizedPropConfig2 != null && (sTSAuthConfigLJJLIIIJLJLI = uploadCustomizedPropConfig2.LJJLIIIJLJLI()) != null && sTSAuthConfigLJJLIIIJLJLI.getAccessKeyId() != null && sTSAuthConfigLJJLIIIJLJLI.getSecretAccessKey() != null && sTSAuthConfigLJJLIIIJLJLI.getSessionToken() != null && sTSAuthConfigLJJLIIIJLJLI.getSpaceName() != null && (uploadCustomizedPropConfig = config.k) != null && uploadCustomizedPropConfig.LJJLIIIJLLLLLLLZ() != null) {
            String accessKeyId = sTSAuthConfigLJJLIIIJLJLI.getAccessKeyId();
            Intrinsics.checkNotNull(accessKeyId);
            String secretAccessKey = sTSAuthConfigLJJLIIIJLJLI.getSecretAccessKey();
            Intrinsics.checkNotNull(secretAccessKey);
            String sessionToken = sTSAuthConfigLJJLIIIJLJLI.getSessionToken();
            Intrinsics.checkNotNull(sessionToken);
            String spaceName = sTSAuthConfigLJJLIIIJLJLI.getSpaceName();
            Intrinsics.checkNotNull(spaceName);
            UploadCustomizedPropConfig uploadCustomizedPropConfig3 = config.k;
            Intrinsics.checkNotNull(uploadCustomizedPropConfig3);
            String strLJJLIIIJLLLLLLLZ = uploadCustomizedPropConfig3.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNull(strLJJLIIIJLLLLLLLZ);
            C2316901Ffp c2316901Ffp = new C2316901Ffp(accessKeyId, secretAccessKey, sessionToken, spaceName, strLJJLIIIJLLLLLLLZ);
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadCustomizedProp.upload customizedPropId:");
            sb.append(aLambdaS0S4100000_9.s0);
            sb.append(";templatePropId:");
            sb.append(aLambdaS0S4100000_9.s3);
            sb.append(";effectZipPath:");
            sb.append(aLambdaS0S4100000_9.s1);
            C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
            C422550Gao.LIZJ(-1, 0, "upload", aLambdaS0S4100000_9.s0, aLambdaS0S4100000_9.s3, (InterfaceC744940T3x) aLambdaS0S4100000_9.l4);
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
            String strLJJLIIIJJIZ = C2316521FfD.LJJLIIIJJIZ();
            Intrinsics.checkNotNullExpressionValue(strLJJLIIIJJIZ, "getAppId(...)");
            long j = Long.parseLong(strLJJLIIIJJIZ);
            final String str = aLambdaS0S4100000_9.s0;
            final String str2 = aLambdaS0S4100000_9.s3;
            final String str3 = aLambdaS0S4100000_9.s1;
            String str4 = aLambdaS0S4100000_9.s2;
            final InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) aLambdaS0S4100000_9.l4;
            c0gu1LIZIZ.LJJJJLL(j, str, str2, str3, str4, c2316901Ffp, null, new IEffectPlatformUploadListener<AddCustomizedEffectResponse>() { // from class: X.0Gan
                @Override // com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener
                public final void LIZ() {
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(Object obj2) {
                    AddCustomizedEffectResponse response = (AddCustomizedEffectResponse) obj2;
                    Intrinsics.checkNotNullParameter(response, "response");
                    C422550Gao.LIZ(response.getEffectZipPath(), response.getIconPath());
                    C0GHI c0ghi2 = C0GHI.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("UploadCustomizedProp.upload onSuccess:customizedPropId:");
                    sb2.append(str);
                    sb2.append(";templatePropId:");
                    sb2.append(str2);
                    sb2.append(";effectZipPath:");
                    sb2.append(str3);
                    C1G59.LJI(c0ghi2, StringBuilderCache.release(sb2));
                    C422550Gao.LIZJ(1, 0, "success", str, str2, interfaceC744940T3x);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(Object obj2, ExceptionResult exception) {
                    String effectZipPath;
                    AddCustomizedEffectResponse addCustomizedEffectResponse = (AddCustomizedEffectResponse) obj2;
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    String iconPath = null;
                    if (addCustomizedEffectResponse != null) {
                        effectZipPath = addCustomizedEffectResponse.getEffectZipPath();
                        iconPath = addCustomizedEffectResponse.getIconPath();
                    } else {
                        effectZipPath = null;
                    }
                    C422550Gao.LIZ(effectZipPath, iconPath);
                    C0GHI c0ghi2 = C0GHI.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("UploadCustomizedProp.upload onFail:errorCode:");
                    sb2.append(exception.LIZ);
                    sb2.append(";errorMsg:");
                    sb2.append(exception.LIZIZ);
                    sb2.append(";customizedPropId:");
                    sb2.append(str);
                    sb2.append(";templatePropId:");
                    sb2.append(str2);
                    sb2.append(";effectZipPath:");
                    sb2.append(str3);
                    C1G59.LJI(c0ghi2, StringBuilderCache.release(sb2));
                    C422550Gao.LIZJ(0, exception.LIZ, exception.LIZIZ, str, str2, interfaceC744940T3x);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S4100000_9(String str, String str2, String str3, String str4, String str5, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.s2 = str2;
        this.s3 = str3;
        this.s1 = str4;
        this.l4 = str5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S4100000_9(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, String str, String str2, String str3, String str4) {
        super(1);
        this.$t = str4;
        this.l4 = objectRef;
        this.s1 = objectRef2;
        this.s0 = str;
        this.s3 = str2;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4100000_9(String str, String str2, String str3, InterfaceC744940T3x interfaceC744940T3x, String str4, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s3 = str2;
        this.s1 = str3;
        this.l4 = interfaceC744940T3x;
        this.s2 = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4100000_9(CreationData creationData, String str, String str2, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.l4 = creationData;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4100000_9(String str, Aweme aweme, String str2, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.s3 = str;
        this.l4 = aweme;
        this.s1 = str2;
        this.s2 = str3;
        this.s0 = str4;
    }
}
