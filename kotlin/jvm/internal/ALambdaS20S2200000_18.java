package kotlin.jvm.internal;

import X.AbstractC747860TFd;
import X.C0RME;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoTransNoteSettingItem;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditMob;
import com.ss.android.ugc.aweme.videoquality.publish.da.VideoQualityBaseMobUtils;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityMaterialType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public class ALambdaS20S2200000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S2200000_18 aLambdaS20S2200000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        GenericTemplateEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS20S2200000_18.l3, (Bundle) aLambdaS20S2200000_18.l2);
        creativeMobEvent.appendParam("enter_from", aLambdaS20S2200000_18.s0);
        creativeMobEvent.appendParam("material_type", aLambdaS20S2200000_18.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S2200000_18 aLambdaS20S2200000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((VideoTransNoteSettingItem) aLambdaS20S2200000_18.l3).LIZIZ.getPageType() == PageApi.PageType.PUBLISH_PAGE) {
            str = "video_post_page";
        } else {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("shoot_way", ((BaseShortVideoContext) aLambdaS20S2200000_18.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("before_status", aLambdaS20S2200000_18.s0);
        creativeMobEvent.appendParam("after_status", aLambdaS20S2200000_18.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S2200000_18 aLambdaS20S2200000_18, Object obj) {
        String strRelease;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("event_name", aLambdaS20S2200000_18.s0);
        creativeMobEvent.appendParam("shoot_way", (String) ((Map) aLambdaS20S2200000_18.l2).get("shoot_way"));
        creativeMobEvent.appendParam("enter_from", (String) ((Map) aLambdaS20S2200000_18.l2).get("enter_from"));
        creativeMobEvent.appendParam("enter_method", (String) ((Map) aLambdaS20S2200000_18.l2).get("enter_method"));
        creativeMobEvent.appendParam("creation_id", (String) ((Map) aLambdaS20S2200000_18.l2).get("creation_id"));
        ((AbstractC747860TFd) aLambdaS20S2200000_18.l3).getClass();
        Iterator it = ArrayIteratorKt.iterator(new Throwable().getStackTrace());
        while (it.hasNext()) {
            String className = ((StackTraceElement) it.next()).getClassName();
            if (!Intrinsics.areEqual(className, CreativeMonitorExperiment.LIZ.getClass().getName())) {
                Intrinsics.checkNotNull(className);
                if (StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) "AVMobServiceImpl", false, 2, (Object) null)) {
                }
            }
            StackTraceElement stackTraceElement = (StackTraceElement) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stackTraceElement.getClassName());
            sb.append("--");
            sb.append(stackTraceElement.getMethodName());
            sb.append("--");
            sb.append(stackTraceElement.getLineNumber());
            strRelease = StringBuilderCache.release(sb);
        }
        strRelease = "";
        creativeMobEvent.appendParam("trace", strRelease);
        creativeMobEvent.appendParam("msg", aLambdaS20S2200000_18.s1);
        creativeMobEvent.appendParam("scene_name", ((AbstractC747860TFd) aLambdaS20S2200000_18.l3).LIZJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S2200000_18 aLambdaS20S2200000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("material_type", VideoQualityMaterialType.VIDEO.getLabel());
        C0RME.LIZ((CreationData) aLambdaS20S2200000_18.l2, creativeMobEvent);
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS20S2200000_18.l2).getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("is_infini", 1);
        VideoQualityBaseMobUtils.LIZ(creativeMobEvent, (CreationData) aLambdaS20S2200000_18.l2, CollectionsKt__CollectionsJVMKt.listOf((InfiniPackData) aLambdaS20S2200000_18.l3), true, aLambdaS20S2200000_18.s0, aLambdaS20S2200000_18.s1);
        List<InfiniClipOriginalData> originDataList = ((InfiniPackData) aLambdaS20S2200000_18.l3).getOriginDataList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
        Iterator<T> it = originDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InfiniClipOriginalData) it.next()).getOriginColorSpace());
        }
        creativeMobEvent.appendParam("origin_color_space", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        creativeMobEvent.appendParam("base_scene", aLambdaS20S2200000_18.s0);
        if (((CreationData) aLambdaS20S2200000_18.l2).getShootModel().getHDPhotoISO() != null) {
            creativeMobEvent.appendParam("te_preview_iso_when_take_picture", ((CreationData) aLambdaS20S2200000_18.l2).getShootModel().getHDPhotoISO());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S2200000_18(VideoTransNoteSettingItem videoTransNoteSettingItem, BaseShortVideoContext baseShortVideoContext, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = videoTransNoteSettingItem;
        this.l2 = baseShortVideoContext;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S2200000_18(CreationData creationData, InfiniPackData infiniPackData, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.l3 = infiniPackData;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S2200000_18(CreationData creationData, Bundle bundle, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = creationData;
        this.l2 = bundle;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS20S2200000_18(String str, String str2, Map<String, String> map, AbstractC747860TFd abstractC747860TFd, String str3) {
        super(1);
        this.$t = str3;
        this.s0 = str;
        this.l2 = str2;
        this.l3 = map;
        this.s1 = abstractC747860TFd;
    }
}
