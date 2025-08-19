package kotlin.jvm.internal;

import X.C0JXG;
import X.C0KLO;
import X.C0L89;
import X.C1344930kzg;
import X.C520490KMq;
import X.InterfaceC520450KMm;
import X.InterfaceC542830LAo;
import android.app.Activity;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.memories.cloudalbum.datasource.EcVideoInfoStatus;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.camera.CameraStickerDSL;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.TextExtraDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PoiRateInfo;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.BizData;
import com.ss.android.ugc.aweme.services.social.composer.slabs.HashTagMarker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.android.ugc.aweme.social.camera.config.base.SocialCameraBaseCreationCreator;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creation.PoiInfo;
import com.ss.ugc.aweme.creation.base.TextExtraType;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public class ALambdaS34S2100000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(C0JXG c0jxg, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0jxg;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, String str2, InterfaceC520450KMm interfaceC520450KMm, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = interfaceC520450KMm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, String str2, Context context, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, String str2, CommentVideoConfig commentVideoConfig, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = commentVideoConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, String str2, LaunchConfig launchConfig, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = launchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, String str2, SocialCameraBaseCreationCreator socialCameraBaseCreationCreator, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = socialCameraBaseCreationCreator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S2100000_12(String str, String str2, String str3, List<ScanResultCrop> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = str3;
    }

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0JXG) aLambdaS34S2100000_12.l2).getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Activity activity = (Activity) aLambdaS34S2100000_12.l2;
        final String str = aLambdaS34S2100000_12.s1;
        final String str2 = aLambdaS34S2100000_12.s0;
        execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: X.0JYp
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                execute.composerService().toolsService().preloadEffectResource(str, str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Activity activity = (Activity) aLambdaS34S2100000_12.l2;
        final String str = aLambdaS34S2100000_12.s1;
        final String str2 = aLambdaS34S2100000_12.s0;
        execute.asyncService(activity, str, new SimpleServiceLoadCallback() { // from class: X.0JYv
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().toolsService().preloadEffectResource(str, str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        BizData bizData = (BizData) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setScanId(aLambdaS34S2100000_12.s0);
        String str = aLambdaS34S2100000_12.s1;
        if (str == null) {
            str = "";
        }
        bizData.setScanTosId(str);
        bizData.setScanCrops((List) aLambdaS34S2100000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS34S2100000_12.s1);
        bizData.setEnterMethod(aLambdaS34S2100000_12.s0);
        bizData.setCommentVideoConfig((CommentVideoConfig) aLambdaS34S2100000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        if (((Boolean) obj).booleanValue() && FileUtils.checkFileExists(aLambdaS34S2100000_12.s0)) {
            ((Function1) aLambdaS34S2100000_12.l2).invoke(aLambdaS34S2100000_12.s0);
        } else {
            ((Function1) aLambdaS34S2100000_12.l2).invoke(aLambdaS34S2100000_12.s1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", EcVideoInfoStatus.FETCH_FAILED);
        creativeMobEvent.appendParam("asset_id", aLambdaS34S2100000_12.s1);
        Integer num = (Integer) aLambdaS34S2100000_12.l2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = Integer.MIN_VALUE;
        }
        creativeMobEvent.appendParam("error_code", iIntValue);
        String str = aLambdaS34S2100000_12.s0;
        if (str == null) {
            str = "unknown error msg";
        }
        creativeMobEvent.appendParam("error_msg", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS34S2100000_12.s1);
        bizData.setEnterFrom(aLambdaS34S2100000_12.s0);
        ((SocialCameraBaseCreationCreator) aLambdaS34S2100000_12.l2).LJIIL(new ALambdaS896S0100000_12(bizData, 855));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(((MomentMemoryManager) aLambdaS34S2100000_12.l2).LIZ);
        String str = aLambdaS34S2100000_12.s1;
        if (str == null) {
            str = aLambdaS34S2100000_12.s0;
        }
        bizData.setShootWay(str);
        String str2 = aLambdaS34S2100000_12.s1;
        if (str2 == null) {
            str2 = aLambdaS34S2100000_12.s0;
        }
        bizData.setEnterFrom(str2);
        bizData.setShootEnterFrom(aLambdaS34S2100000_12.s0);
        bizData.activity(AFLambdaS365S0000000_12.get$arr$(188));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(aLambdaS34S2100000_12.s0.length());
        hashtagMarker.setEnd(hashtagMarker.getStart() + aLambdaS34S2100000_12.s1.length());
        hashtagMarker.setHashtag(((Context) aLambdaS34S2100000_12.l2).getString(R.string.__res_0x7f111778));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        HashTagMarker hashtagMarker = (HashTagMarker) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(aLambdaS34S2100000_12.s0.length());
        hashtagMarker.setEnd(hashtagMarker.getStart() + aLambdaS34S2100000_12.s1.length());
        hashtagMarker.setName(((Context) aLambdaS34S2100000_12.l2).getString(R.string.__res_0x7f111778));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        TextExtraDsl hashtagMarker = (TextExtraDsl) obj;
        Intrinsics.checkNotNullParameter(hashtagMarker, "$this$hashtagMarker");
        hashtagMarker.setStart(aLambdaS34S2100000_12.s0.length());
        hashtagMarker.setEnd(hashtagMarker.getStart() + aLambdaS34S2100000_12.s1.length());
        hashtagMarker.setType(TextExtraType.TextExtraTypeHashTag);
        hashtagMarker.setHashtag(((Context) aLambdaS34S2100000_12.l2).getString(R.string.__res_0x7f111778));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        CameraStickerDSL stickerConfig = (CameraStickerDSL) obj;
        Intrinsics.checkNotNullParameter(stickerConfig, "$this$stickerConfig");
        String str = aLambdaS34S2100000_12.s1;
        if (str != null) {
            stickerConfig.quickFlashSticker(new ALambdaS63S1000000_12(str, 36));
        }
        if (((C1344930kzg) aLambdaS34S2100000_12.l2).LJJIIJZLJL && StringExtKt.isNotNullOrEmpty(aLambdaS34S2100000_12.s0) && HashTagStickerNewStyle.getEnable()) {
            stickerConfig.newHashtagSticker(new ALambdaS137S1100000_12(aLambdaS34S2100000_12.s0, (C1344930kzg) aLambdaS34S2100000_12.l2, 15));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.m956import(new ALambdaS63S1000000_12(aLambdaS34S2100000_12.s1, 47));
        editor.basic(new ALambdaS137S1100000_12((AIGCStickerModel) aLambdaS34S2100000_12.l2, aLambdaS34S2100000_12.s0, 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.m956import(new ALambdaS63S1000000_12(aLambdaS34S2100000_12.s1, 49));
        editor.basic(new ALambdaS137S1100000_12((AIGCStickerModel) aLambdaS34S2100000_12.l2, aLambdaS34S2100000_12.s0, 17));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        String strLJ;
        String strLJ2;
        String strLJ3;
        String shootEnterFrom;
        String shootWay;
        String enterFrom;
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        String str = aLambdaS34S2100000_12.s1;
        if (str != null) {
            mob.setContentType(str);
        }
        mob.setContentSource(aLambdaS34S2100000_12.s0);
        com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob mob2 = ((LaunchConfig) aLambdaS34S2100000_12.l2).getMob();
        if (mob2 == null || (enterFrom = mob2.getEnterFrom()) == null || (strLJ = C0L89.LJ(enterFrom)) == null) {
            strLJ = "flashback";
        }
        mob.setEnterFrom(strLJ);
        com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob mob3 = ((LaunchConfig) aLambdaS34S2100000_12.l2).getMob();
        if (mob3 == null || (shootWay = mob3.getShootWay()) == null || (strLJ2 = C0L89.LJ(shootWay)) == null) {
            strLJ2 = "self_share";
        }
        mob.setShootWay(strLJ2);
        com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob mob4 = ((LaunchConfig) aLambdaS34S2100000_12.l2).getMob();
        if (mob4 == null || (shootEnterFrom = mob4.getShootEnterFrom()) == null || (strLJ3 = C0L89.LJ(shootEnterFrom)) == null) {
            strLJ3 = "unknown";
        }
        mob.setShootEnterFrom(strLJ3);
        mob.setPassThrough(MapsKt__MapsKt.mutableMapOf(new Pair("today_in_past", ProfileManager.VERSION)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        List<C520490KMq> imageList;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        File[] fileArrListFiles = new File(aLambdaS34S2100000_12.s0).listFiles();
        ArrayList arrayList = null;
        if (fileArrListFiles != null) {
            C0KLO c0klo = (C0KLO) aLambdaS34S2100000_12.l2;
            arrayList = new ArrayList();
            AVPublishInfo aVPublishInfoLIZJ = c0klo.LIZJ();
            if (aVPublishInfoLIZJ != null && (imageList = aVPublishInfoLIZJ.getImageList()) != null) {
                int i = 0;
                for (Object obj2 : imageList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C520490KMq c520490KMq = (C520490KMq) obj2;
                    int length = fileArrListFiles.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            File file = fileArrListFiles[i3];
                            if (Intrinsics.areEqual(file.getAbsolutePath(), c520490KMq.LIZLLL)) {
                                String absolutePath = file.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                arrayList.add(absolutePath);
                                break;
                            }
                            i3++;
                        }
                    }
                    i = i2;
                }
            }
        }
        ILocalLifeService.DefaultImpls.createNewDraft$default(execute.localLifeService(), ((C0KLO) aLambdaS34S2100000_12.l2).getContext(), arrayList, aLambdaS34S2100000_12.s1, null, 8, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(AFLambdaS362S0000000_9.get$arr$(463)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS137S1100000_12(aLambdaS34S2100000_12.s1, (InterfaceC542830LAo) aLambdaS34S2100000_12.l2, 96)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS137S1100000_12(aLambdaS34S2100000_12.s0, (InterfaceC542830LAo) aLambdaS34S2100000_12.l2, 97)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS34S2100000_12 aLambdaS34S2100000_12, Object obj) {
        boolean z;
        String str;
        long jLongValue;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        String str2 = aLambdaS34S2100000_12.s0;
        if (str2 == null) {
            str2 = "";
        }
        bizData.setEnterFrom(str2);
        String str3 = aLambdaS34S2100000_12.s1;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            z = false;
        } else {
            z = true;
        }
        String str4 = null;
        if (!(!z) || str3 == null) {
            str3 = "comment_page";
        }
        bizData.setShootWay(str3);
        Object obj2 = ((InterfaceC520450KMm) aLambdaS34S2100000_12.l2).getLogParams().get("poi_id");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        Object obj3 = ((InterfaceC520450KMm) aLambdaS34S2100000_12.l2).getLogParams().get("poi_name");
        if (obj3 instanceof String) {
            str4 = (String) obj3;
        }
        bizData.setPoi(new PoiInfo(str, str4, null, null, null));
        String rateId = ((InterfaceC520450KMm) aLambdaS34S2100000_12.l2).getRateId();
        Long lValueOf = Long.valueOf(((InterfaceC520450KMm) aLambdaS34S2100000_12.l2).getRateGrade().longValue());
        String rateContent = ((InterfaceC520450KMm) aLambdaS34S2100000_12.l2).getRateContent();
        Number tabId = ((InterfaceC520450KMm) aLambdaS34S2100000_12.l2).getTabId();
        if (tabId != null) {
            jLongValue = tabId.longValue();
        } else {
            jLongValue = 0;
        }
        bizData.setPoiRatingInfo(new PoiRateInfo(rateId, lValueOf, rateContent, 1, jLongValue, 1L));
        bizData.setNotResetPublishInfo(Boolean.TRUE);
        Number selfPageShow = ((InterfaceC520450KMm) aLambdaS34S2100000_12.l2).getSelfPageShow();
        if (selfPageShow != null) {
            bizData.setCreateAwemeParams(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_self_page_show", selfPageShow.toString())));
        }
        if (((Boolean) PoiCommentAsNoteExperiment.LIZ.getValue()).booleanValue()) {
            bizData.getCreateAwemeParams().put("publish_way", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(Activity activity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = activity;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(MomentMemoryManager momentMemoryManager, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = momentMemoryManager;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, InterfaceC542830LAo interfaceC542830LAo, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = interfaceC542830LAo;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, AIGCStickerModel aIGCStickerModel, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = aIGCStickerModel;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, C1344930kzg c1344930kzg, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = c1344930kzg;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, Integer num, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = num;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2100000_12(String str, C0KLO c0klo, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = c0klo;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S2100000_12(String str, String str2, Function1<? super String, Unit> function1, String str3) {
        super(1);
        this.$t = str3;
        this.s0 = str;
        this.l2 = str2;
        this.s1 = function1;
    }
}
