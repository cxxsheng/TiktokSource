package kotlin.jvm.internal;

import X.C0RYG;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1750190vXK;
import X.C677870Qbe;
import android.app.Activity;
import android.view.ViewGroup;
import com.bytedance.android.ug.expore.widget.minigame.CommonKVStorageResp;
import com.bytedance.android.ug.expore.widget.minigame.MiniGameWidgetUpdateManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.edit.BasicConfigDsl;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlDSL;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Images;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS27S0001000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0001000_12(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        ViewGroup.LayoutParams configLayoutParams = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(configLayoutParams, "$this$configLayoutParams");
        configLayoutParams.width = aLambdaS27S0001000_12.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_success", aLambdaS27S0001000_12.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        videoComposer.images(new ALambdaS27S0001000_12(aLambdaS27S0001000_12.i0, 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.setMinCount(0);
        selectControl.setMaxCount(Integer.valueOf(aLambdaS27S0001000_12.i0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        if (aLambdaS27S0001000_12.i0 == 1) {
            bizData.setSocialExpress(3);
        }
        bizData.setShootWay("profile_bio");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        BasicConfigDsl basicConfig = (BasicConfigDsl) obj;
        Intrinsics.checkNotNullParameter(basicConfig, "$this$basicConfig");
        basicConfig.location(AFLambdaS365S0000000_12.get$arr$(785));
        basicConfig.setEndTime(Integer.valueOf(aLambdaS27S0001000_12.i0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event");
        sb.append(aLambdaS27S0001000_12.i0);
        sb.append(" report server success");
        UpdateLogKt.LJFF(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        CommonKVStorageResp commonKVStorageResp = (CommonKVStorageResp) obj;
        MiniGameWidgetUpdateManager.LIZ.offer(Integer.valueOf(aLambdaS27S0001000_12.i0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRemoteInstalledWidgetData result:");
        sb.append(commonKVStorageResp.getErrorNo());
        sb.append(' ');
        sb.append(commonKVStorageResp.getErrorMsg());
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        MediaQueryBusinessManager.LIZIZ.getClass();
        MediaQueryBusinessManager mediaQueryBusinessManagerLIZ = C677870Qbe.LIZ();
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        Iterator it = CollectionsKt___CollectionsKt.take(mediaQueryBusinessManagerLIZ.LIZ(topActivity, aLambdaS27S0001000_12.i0, 1, new C0RYG(null, 0L, 0L, "DESC", null, null, false, false, 1015), 8), aLambdaS27S0001000_12.i0).iterator();
        while (it.hasNext()) {
            infiniEditor.instance(new ALambdaS896S0100000_12((MediaModel) it.next(), 1133));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        Images images = (Images) obj;
        Intrinsics.checkNotNullParameter(images, "$this$images");
        MediaQueryBusinessManager.LIZIZ.getClass();
        MediaQueryBusinessManager mediaQueryBusinessManagerLIZ = C677870Qbe.LIZ();
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        Iterator it = CollectionsKt___CollectionsKt.take(mediaQueryBusinessManagerLIZ.LIZ(topActivity, aLambdaS27S0001000_12.i0, 1, new C0RYG(null, 0L, 0L, "DESC", null, null, false, false, 1015), 8), aLambdaS27S0001000_12.i0).iterator();
        while (it.hasNext()) {
            images.image(new ALambdaS896S0100000_12((MediaModel) it.next(), 1134));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS27S0001000_12 aLambdaS27S0001000_12, Object obj) {
        BaseResponse.ServerTimeExtra serverTimeExtra;
        BaseResponse baseResponse = (BaseResponse) obj;
        CrashlyticsWrapper.log(String.valueOf(baseResponse));
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && (baseResponse == null || baseResponse.error_code != 0)) {
            C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
        }
        if (aLambdaS27S0001000_12.i0 == 59) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IMKevaConfig.Companion.getClass();
            Map<String, Long> bizSessionHideStatus = C1750190vXK.LIZ().getBizSessionHideStatus();
            if (bizSessionHideStatus != null && (true ^ bizSessionHideStatus.isEmpty())) {
                linkedHashMap.putAll(bizSessionHideStatus);
            }
            long j = 1000;
            long jCurrentTimeMillis = System.currentTimeMillis() / j;
            if (baseResponse != null && (serverTimeExtra = baseResponse.extra) != null && Long.valueOf(serverTimeExtra.now) != null) {
                BaseResponse.ServerTimeExtra serverTimeExtra2 = baseResponse.extra;
                Intrinsics.checkNotNull(serverTimeExtra2);
                jCurrentTimeMillis = serverTimeExtra2.now / j;
            }
            try {
                linkedHashMap.put("pigeon_csb", Long.valueOf(jCurrentTimeMillis));
                C1750190vXK.LIZ().setBizSessionHideStatus(linkedHashMap);
                IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateKevaHideSessionData: ");
                sb.append(linkedHashMap);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.dis38.NoticeConfigModel$setGroupHide$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                IMModuleTag iMModuleTag2 = IMModuleTag.SESSION_LIST;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateKevaHideSessionData error: ");
                sb2.append(th.getMessage());
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }
}
