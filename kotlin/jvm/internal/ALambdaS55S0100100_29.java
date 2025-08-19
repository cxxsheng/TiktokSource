package kotlin.jvm.internal;

import X.AbstractC1376060lnt;
import X.C0LS5;
import X.C1368780lc9;
import X.C1370260leX;
import X.C1373270ljO;
import X.C1376640lop;
import X.C1376660lor;
import X.C1376850lpA;
import X.C1376910lpG;
import X.C1376980lpN;
import X.C2274291DtI;
import X.C676260QXt;
import X.C677850Qbc;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ilasdk.jni.Face;
import com.bytedance.ilasdk.jni.FaceVector;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effectplatform.MobEventFavoriteStickerListener;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectListListener;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchPanelInfoListener;
import com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment;
import com.ss.android.ugc.aweme.im.face2face.group.api.F2fGroupUserResponse;
import com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceUser;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fLocaltionFailException;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.memories.importpipeline.ImportProcessor;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.property.EditBeautyFixILASDKCrash;
import com.ss.android.ugc.aweme.property.EditPageAddBeauty;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategoryData;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategoryResp;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMonitor;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV2;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV3;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public class ALambdaS55S0100100_29 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(long j, C1368780lc9 c1368780lc9, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c1368780lc9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(long j, ImportProcessor importProcessor, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = importProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(long j, LaunchConfig launchConfig, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = launchConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(long j, InfiniPlayControlComponentV2 infiniPlayControlComponentV2, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = infiniPlayControlComponentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(long j, InfiniPlayControlComponentV3 infiniPlayControlComponentV3, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = infiniPlayControlComponentV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(MobEventFetchEffectListListener mobEventFetchEffectListListener, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = mobEventFetchEffectListListener;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(MobEventFetchPanelInfoListener mobEventFetchPanelInfoListener, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = mobEventFetchPanelInfoListener;
        this.j1 = j;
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
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, true, true, ((InfiniPlayControlComponentV2) aLambdaS55S0100100_29.l0).p, false, 0, (int) aLambdaS55S0100100_29.j1, null, false, 0, 1969);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, true, true, ((InfiniPlayControlComponentV2) aLambdaS55S0100100_29.l0).p, false, 0, (int) aLambdaS55S0100100_29.j1, null, false, 0, 1969);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, ((InfiniPlayControlComponentV3) aLambdaS55S0100100_29.l0).n, false, false, false, 0, (int) aLambdaS55S0100100_29.j1, null, false, 0, 1981);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, true, true, ((InfiniPlayControlComponentV3) aLambdaS55S0100100_29.l0).n, false, 0, (int) aLambdaS55S0100100_29.j1, null, false, 0, 1969);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, true, true, ((InfiniPlayControlComponentV3) aLambdaS55S0100100_29.l0).n, false, 0, (int) aLambdaS55S0100100_29.j1, null, false, 0, 1969);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        C1373270ljO setState = (C1373270ljO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373270ljO.LIZ(setState, true, true, ((InfiniPlayControlComponentV3) aLambdaS55S0100100_29.l0).n, false, 0, (int) aLambdaS55S0100100_29.j1, null, false, 0, 1969);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("api_type", C1370260leX.LIZ(((MobEventFetchEffectListListener) aLambdaS55S0100100_29.l0).LIZ));
        creativeMobEvent.appendParam("duration", aLambdaS55S0100100_29.j1);
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("hit_cache", Boolean.valueOf(((MobEventFetchEffectListListener) aLambdaS55S0100100_29.l0).LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        C0LS5 info = (C0LS5) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        String str = info.LIZ;
        if (str == null || str.length() == 0) {
            ((RecommendFrameUploadServiceImpl) aLambdaS55S0100100_29.l0).LJFF(-6, System.currentTimeMillis() - aLambdaS55S0100100_29.j1, info.LIZIZ, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "color_filter");
        creativeMobEvent.appendParam("duration", aLambdaS55S0100100_29.j1);
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("resource_id", ((C1368780lc9) aLambdaS55S0100100_29.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        Throwable th = (Throwable) obj;
        ((C1376640lop) aLambdaS55S0100100_29.l0).LIZ(-1, 0, aLambdaS55S0100100_29.j1);
        C1376850lpA c1376850lpA = ((C1376640lop) aLambdaS55S0100100_29.l0).p;
        if (c1376850lpA != null) {
            c1376850lpA.LIZIZ("group_get");
        }
        C1376910lpG.LIZLLL("group_get", th);
        ((C1376640lop) aLambdaS55S0100100_29.l0).e.setValue(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS55S0100100_29.j1);
        creativeMobEvent.appendParam("image_cnt", ((ImportProcessor) aLambdaS55S0100100_29.l0).LIZIZ());
        creativeMobEvent.appendParam("video_cnt", ((ImportProcessor) aLambdaS55S0100100_29.l0).LIZLLL());
        creativeMobEvent.appendParam("hit_opt", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str2 = ((MobEventFavoriteStickerListener) aLambdaS55S0100100_29.l0).LIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("api_type", C1370260leX.LIZ(str2));
        creativeMobEvent.appendParam("duration", aLambdaS55S0100100_29.j1);
        creativeMobEvent.appendParam("status", 0);
        List<String> list = ((MobEventFavoriteStickerListener) aLambdaS55S0100100_29.l0).LIZJ;
        if (list != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            str3 = str;
        }
        creativeMobEvent.appendParam("prop_Id", str3);
        creativeMobEvent.appendParam("is_favorite", ((MobEventFavoriteStickerListener) aLambdaS55S0100100_29.l0).LIZLLL ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        String enterMethod;
        String strLJJIIZI;
        int i;
        Mob mob;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS55S0100100_29.j1);
        LaunchConfig launchConfig = (LaunchConfig) aLambdaS55S0100100_29.l0;
        if (launchConfig == null || (mob = launchConfig.getMob()) == null || (enterMethod = mob.getEnterMethod()) == null) {
            enterMethod = "unknown";
        }
        creativeMobEvent.appendParam("enter_method", enterMethod);
        LaunchConfig launchConfig2 = (LaunchConfig) aLambdaS55S0100100_29.l0;
        List<MemoriesThemeVideoServerInfo> themeVideoInfo = null;
        if (launchConfig2 != null) {
            strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig2);
        } else {
            strLJJIIZI = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
        LaunchConfig launchConfig3 = (LaunchConfig) aLambdaS55S0100100_29.l0;
        if (launchConfig3 != null) {
            themeVideoInfo = launchConfig3.getThemeVideoInfo();
        }
        if (themeVideoInfo != null && !themeVideoInfo.isEmpty()) {
            i = 0;
        } else {
            i = 1;
        }
        creativeMobEvent.appendParam("has_memories_recall", 1 ^ i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        String strLIZ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobEventFetchPanelInfoListener mobEventFetchPanelInfoListener = (MobEventFetchPanelInfoListener) aLambdaS55S0100100_29.l0;
        if (TextUtils.equals(mobEventFetchPanelInfoListener.LIZ, "default")) {
            strLIZ = "effect_panel_info";
        } else {
            strLIZ = C1370260leX.LIZ(mobEventFetchPanelInfoListener.LIZ);
        }
        creativeMobEvent.appendParam("api_type", strLIZ);
        creativeMobEvent.appendParam("duration", aLambdaS55S0100100_29.j1);
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("hit_cache", Boolean.valueOf(((MobEventFetchPanelInfoListener) aLambdaS55S0100100_29.l0).LIZJ));
        creativeMobEvent.appendParam("with_category_effects", Boolean.valueOf(((MobEventFetchPanelInfoListener) aLambdaS55S0100100_29.l0).LIZLLL));
        creativeMobEvent.appendParam("request_merge", Boolean.valueOf(((MobEventFetchPanelInfoListener) aLambdaS55S0100100_29.l0).LJ));
        creativeMobEvent.appendParam("paging_request", Boolean.valueOf(((MobEventFetchPanelInfoListener) aLambdaS55S0100100_29.l0).LJFF));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) throws NumberFormatException {
        long j;
        String string;
        String uid;
        List participantList = (List) obj;
        Intrinsics.checkNotNullParameter(participantList, "participantList");
        ArrayList arrayList = new ArrayList();
        Map map = MapsKt__MapsKt.toMap(participantList);
        IMUser iMUser = ((FriendActiveNotificationWidget) aLambdaS55S0100100_29.l0).user;
        if (iMUser != null && (uid = iMUser.getUid()) != null) {
            j = Long.parseLong(uid);
        } else {
            j = 0;
        }
        if (!map.containsKey(Long.valueOf(j))) {
            Long lValueOf = Long.valueOf(j);
            CharSequence text = ((FriendActiveNotificationWidget) aLambdaS55S0100100_29.l0).nameTv.getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            arrayList.add(new Pair(lValueOf, string));
        }
        PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJJLI(aLambdaS55S0100100_29.j1, arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) throws NumberFormatException {
        long j;
        String uid;
        List participantList = (List) obj;
        Intrinsics.checkNotNullParameter(participantList, "participantList");
        ArrayList arrayList = new ArrayList();
        Map map = MapsKt__MapsKt.toMap(participantList);
        IMUser iMUser = ((FriendActiveNotificationWidgetNB) aLambdaS55S0100100_29.l0).b;
        if (iMUser != null && (uid = iMUser.getUid()) != null) {
            j = Long.parseLong(uid);
        } else {
            j = 0;
        }
        if (!map.containsKey(Long.valueOf(j))) {
            Long lValueOf = Long.valueOf(j);
            String str = ((FriendActiveNotificationWidgetNB) aLambdaS55S0100100_29.l0).d;
            if (str == null) {
                str = "";
            }
            arrayList.add(new Pair(lValueOf, str));
        }
        PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJJLI(aLambdaS55S0100100_29.j1, arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        List<CKGenericTemplateModel> arrayList;
        List<GenericTemplateCategory> categories;
        Object next;
        GenericTemplateCategoryData genericTemplateCategoryData;
        GenericTemplateCategoryData genericTemplateCategoryData2;
        DataInfos data_infos;
        GenericTemplateCategoryResp it = (GenericTemplateCategoryResp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getStatus_code() == 0) {
            List<GenericTemplateCategoryData> data = it.getData();
            DataInfos data_infos2 = null;
            if (data != null && (genericTemplateCategoryData2 = (GenericTemplateCategoryData) CollectionsKt___CollectionsKt.firstOrNull((List) data)) != null && (data_infos = genericTemplateCategoryData2.getData_infos()) != null) {
                arrayList = data_infos.getTemplate_list();
            } else {
                arrayList = null;
            }
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
            AppGenericTemplateService.LJJIII((TemplateRequestModel) aLambdaS55S0100100_29.l0, arrayList);
            AppGenericTemplateService.LJJIIJ((TemplateRequestModel) aLambdaS55S0100100_29.l0, arrayList);
            GenericTemplatePanelData genericTemplatePanelData = AppGenericTemplateService.LJII;
            if (genericTemplatePanelData != null && (categories = genericTemplatePanelData.getCategories()) != null) {
                long j = aLambdaS55S0100100_29.j1;
                Iterator<T> it2 = categories.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((GenericTemplateCategory) next).getId() == j) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                GenericTemplateCategory genericTemplateCategory = (GenericTemplateCategory) next;
                if (genericTemplateCategory != null) {
                    List<GenericTemplateCategoryData> data2 = it.getData();
                    if (data2 != null && (genericTemplateCategoryData = (GenericTemplateCategoryData) CollectionsKt___CollectionsKt.firstOrNull((List) data2)) != null) {
                        data_infos2 = genericTemplateCategoryData.getData_infos();
                    }
                    genericTemplateCategory.setData_infos(data_infos2);
                }
            }
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            return Observable.just(arrayList);
        }
        return Observable.just(new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        int i;
        String string;
        Throwable th = (Throwable) obj;
        ((F2fGroupCreateFragment) aLambdaS55S0100100_29.l0).wV(-1, aLambdaS55S0100100_29.j1);
        String str = "";
        if (th instanceof F2fLocaltionFailException) {
            i = -100;
            C1376910lpG.LIZ(((F2fGroupCreateFragment) aLambdaS55S0100100_29.l0).uV().c, false, -100, "locate failed", ((F2fLocaltionFailException) th).getLocationException());
            Context context = ((F2fGroupCreateFragment) aLambdaS55S0100100_29.l0).getContext();
            if (context != null && (string = context.getString(R.string.__res_0x7f11339f)) != null) {
                str = string;
            }
        } else {
            i = -500;
            C1376910lpG.LIZ(((F2fGroupCreateFragment) aLambdaS55S0100100_29.l0).uV().c, false, -500, "unknown", null);
        }
        Integer numValueOf = Integer.valueOf(i);
        C1376980lpN.LIZIZ = false;
        C1376980lpN.LIZJ = null;
        C1376980lpN.LIZLLL = numValueOf;
        C1376980lpN.LJ = str;
        float f = C1376660lor.LIZ;
        C1376660lor.LIZIZ(((F2fGroupCreateFragment) aLambdaS55S0100100_29.l0).getContext(), str);
        AbstractC1376060lnt abstractC1376060lnt = ((F2fGroupCreateFragment) aLambdaS55S0100100_29.l0).e;
        if (abstractC1376060lnt != null) {
            abstractC1376060lnt.LIZ();
        }
        C1376850lpA c1376850lpA = ((F2fGroupCreateFragment) aLambdaS55S0100100_29.l0).j;
        if (c1376850lpA != null) {
            c1376850lpA.LIZIZ("command_verify");
        }
        C1376910lpG.LIZLLL("command_verify", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        int size;
        F2fGroupUserResponse f2fGroupUserResponse = (F2fGroupUserResponse) obj;
        if (f2fGroupUserResponse.LJJLIIJ() > 0) {
            ((C1376640lop) aLambdaS55S0100100_29.l0).j = TimeUnit.SECONDS.toMillis(f2fGroupUserResponse.LJJLIIJ());
        }
        C1376640lop c1376640lop = (C1376640lop) aLambdaS55S0100100_29.l0;
        int iLJJLIIIJLLLLLLLZ = f2fGroupUserResponse.LJJLIIIJLLLLLLLZ();
        long j = aLambdaS55S0100100_29.j1;
        List<Face2FaceUser> userList = f2fGroupUserResponse.getUserList();
        if (userList != null) {
            size = userList.size();
        } else {
            size = 0;
        }
        c1376640lop.LIZ(iLJJLIIIJLLLLLLLZ, size, j);
        if (f2fGroupUserResponse.LJJLL()) {
            MutableLiveData<List<Face2FaceUser>> mutableLiveData = ((C1376640lop) aLambdaS55S0100100_29.l0).d;
            List<Face2FaceUser> userList2 = f2fGroupUserResponse.getUserList();
            if (userList2 == null) {
                userList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            mutableLiveData.setValue(userList2);
            ((C1376640lop) aLambdaS55S0100100_29.l0).f.setValue(Integer.valueOf(f2fGroupUserResponse.LJJLJLI()));
            ((C1376640lop) aLambdaS55S0100100_29.l0).g.setValue(f2fGroupUserResponse.LJJLJ());
        } else {
            C1376850lpA c1376850lpA = ((C1376640lop) aLambdaS55S0100100_29.l0).p;
            if (c1376850lpA != null) {
                c1376850lpA.LIZIZ("group_get");
            }
            Intrinsics.checkNotNull(f2fGroupUserResponse);
            C1376910lpG.LIZJ("group_get", f2fGroupUserResponse, f2fGroupUserResponse);
            ((C1376640lop) aLambdaS55S0100100_29.l0).e.setValue(Integer.valueOf(f2fGroupUserResponse.LJJLIIIJLLLLLLLZ()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS55S0100100_29 aLambdaS55S0100100_29, Object obj) {
        float fGetProportion;
        Pair pair = (Pair) obj;
        if (BeautyArchitectureTransformation.LIZ()) {
            ((InfiniBeautyPanelComponent) aLambdaS55S0100100_29.l0).bM0().LJ(System.currentTimeMillis() - aLambdaS55S0100100_29.j1, "end");
        } else {
            InfiniBeautyMonitor.LIZIZ(((InfiniBeautyPanelComponent) aLambdaS55S0100100_29.l0).getCreationData(), "end", System.currentTimeMillis() - aLambdaS55S0100100_29.j1);
        }
        boolean z = false;
        int iCoerceAtLeast = 0;
        float fCoerceAtLeast = 0.0f;
        for (FaceVector faceVector : (Iterable) pair.getFirst()) {
            if (!faceVector.isEmpty()) {
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, faceVector.size());
                if (((Boolean) EditBeautyFixILASDKCrash.LIZ.getValue()).booleanValue()) {
                    Iterator<Face> it = faceVector.iterator();
                    while (it.hasNext()) {
                        Face next = it.next();
                        if (next != null) {
                            fGetProportion = next.GetProportion();
                        } else {
                            fGetProportion = 0.0f;
                        }
                        fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast, fGetProportion);
                    }
                } else {
                    Iterator<Face> it2 = faceVector.iterator();
                    while (it2.hasNext()) {
                        fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast, it2.next().GetProportion());
                    }
                }
                z = true;
            }
        }
        if (!z || fCoerceAtLeast < EditPageAddBeauty.LIZIZ().LJ()) {
            Activity activityLJ = C2274291DtI.LJ((InfiniBeautyPanelComponent) aLambdaS55S0100100_29.l0);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = "美颜仅对人脸生效";
            c677850Qbc.LIZ.LIZJ = new C676260QXt(0, 0.0d, 7);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
            if (BeautyArchitectureTransformation.LIZ()) {
                ((InfiniBeautyPanelComponent) aLambdaS55S0100100_29.l0).bM0().LJIIZILJ();
            } else {
                InfiniBeautyMobHelper.LJIILL(((InfiniBeautyPanelComponent) aLambdaS55S0100100_29.l0).getCreationData());
            }
        }
        if (BeautyArchitectureTransformation.LIZ()) {
            ((InfiniBeautyPanelComponent) aLambdaS55S0100100_29.l0).bM0().LJII(iCoerceAtLeast);
        } else {
            InfiniBeautyMobHelper.LJIJ(iCoerceAtLeast);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(C1376640lop c1376640lop, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1376640lop;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(FriendActiveNotificationWidgetNB friendActiveNotificationWidgetNB, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = friendActiveNotificationWidgetNB;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(TemplateRequestModel templateRequestModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = templateRequestModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(InfiniBeautyPanelComponent infiniBeautyPanelComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniBeautyPanelComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(RecommendFrameUploadServiceImpl recommendFrameUploadServiceImpl, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = recommendFrameUploadServiceImpl;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(MobEventFavoriteStickerListener mobEventFavoriteStickerListener, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = mobEventFavoriteStickerListener;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(FriendActiveNotificationWidget friendActiveNotificationWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = friendActiveNotificationWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0100100_29(F2fGroupCreateFragment f2fGroupCreateFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = f2fGroupCreateFragment;
        this.j1 = j;
    }
}
