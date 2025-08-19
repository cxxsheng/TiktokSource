package kotlin.jvm.internal;

import X.C520490KMq;
import X.C737920SqJ;
import X.InterfaceC520530KMu;
import X.InterfaceC738050SqW;
import android.app.Activity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelComponent;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS13S0300100_17 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0300100_17 aLambdaS13S0300100_17, Object obj) {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS13S0300100_17.j3 - ((C737920SqJ) aLambdaS13S0300100_17.l1).LIZ);
        creativeMobEvent.appendParam("ts_click_entrance", ((C737920SqJ) aLambdaS13S0300100_17.l1).LIZ);
        creativeMobEvent.appendParam("ts_show", aLambdaS13S0300100_17.j3);
        if (((TextStickerV2) aLambdaS13S0300100_17.l2) != null) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_modify", i);
        creativeMobEvent.appendParam("from", ((C737920SqJ) aLambdaS13S0300100_17.l1).LIZIZ.LIZ);
        creativeMobEvent.appendParam("content_type", ((IEditDataDelegate) aLambdaS13S0300100_17.l0).getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((IEditDataDelegate) aLambdaS13S0300100_17.l0).getMobData().getContentSource());
        creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((IEditDataDelegate) aLambdaS13S0300100_17.l0).getShortVideoContext().getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0300100_17 aLambdaS13S0300100_17, Object obj) {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS13S0300100_17.j3 - ((C737920SqJ) aLambdaS13S0300100_17.l0).LIZ);
        creativeMobEvent.appendParam("ts_click_entrance", ((C737920SqJ) aLambdaS13S0300100_17.l0).LIZ);
        creativeMobEvent.appendParam("ts_show", aLambdaS13S0300100_17.j3);
        if (((InterfaceC738050SqW) aLambdaS13S0300100_17.l1) != null) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_modify", i);
        creativeMobEvent.appendParam("from", ((C737920SqJ) aLambdaS13S0300100_17.l0).LIZIZ.LIZ);
        creativeMobEvent.appendParam("content_type", ((InfiniEditTextPanelComponent) aLambdaS13S0300100_17.l2).jy().LIZLLL().getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((InfiniEditTextPanelComponent) aLambdaS13S0300100_17.l2).jy().LIZLLL().getMobData().getContentSource());
        creativeMobEvent.appendParam("enter_from", ((InfiniEditTextPanelComponent) aLambdaS13S0300100_17.l2).jy().LIZLLL().getMobData().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((InfiniEditTextPanelComponent) aLambdaS13S0300100_17.l2).jy().LIZLLL().getShortVideoContext().getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0300100_17 aLambdaS13S0300100_17, Object obj) {
        String musicId;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ILocalLifeService iLocalLifeServiceLocalLifeService = execute.localLifeService();
        Activity activity = (Activity) aLambdaS13S0300100_17.l0;
        PoiImageEditConfig.Builder builder = new PoiImageEditConfig.Builder();
        List<C520490KMq> imageList = ((AVPublishInfo) aLambdaS13S0300100_17.l2).getImageList();
        ArrayList<String> arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList, 10));
        Iterator<T> it = imageList.iterator();
        while (it.hasNext()) {
            String str7 = ((C520490KMq) it.next()).LIZJ;
            if (str7 == null) {
                str7 = "";
            }
            arrayList.add(str7);
        }
        builder.setImageList(arrayList);
        AVMusic music = ((AVPublishInfo) aLambdaS13S0300100_17.l2).getMusic();
        if (music != null) {
            musicId = music.getMusicId();
        } else {
            musicId = null;
        }
        builder.setMusicId(musicId);
        builder.needLoadMusic(true);
        builder.showMusicController(true);
        builder.autoPlayMusic(true);
        builder.setCreationId(((AVPublishInfo) aLambdaS13S0300100_17.l2).getCreationId());
        builder.setRequestCode(10007);
        Object obj2 = ((InterfaceC520530KMu) aLambdaS13S0300100_17.l1).getLogParams().get("poi_id");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        builder.setPoiId(str);
        builder.setLogParams(((InterfaceC520530KMu) aLambdaS13S0300100_17.l1).getLogParams());
        Object obj3 = ((InterfaceC520530KMu) aLambdaS13S0300100_17.l1).getLogParams().get("enter_from");
        if (obj3 instanceof String) {
            str2 = (String) obj3;
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() <= 0) {
            str2 = "comment_publish_card";
        }
        builder.setEnterFrom(str2);
        Object obj4 = ((InterfaceC520530KMu) aLambdaS13S0300100_17.l1).getLogParams().get("shoot_way");
        if (!(obj4 instanceof String) || (str3 = (String) obj4) == null || str3.length() <= 0) {
            str3 = "comment_page";
        }
        builder.setShootWay(str3);
        builder.setContentSource("upload");
        builder.setAutoPlay(true);
        builder.showSetting(true);
        builder.setStartTime(aLambdaS13S0300100_17.j3);
        builder.setEditPageToast(((InterfaceC520530KMu) aLambdaS13S0300100_17.l1).getEditPageToast());
        builder.setHideEditToolbar(((InterfaceC520530KMu) aLambdaS13S0300100_17.l1).getHideEditToolbar());
        builder.setMusicPanelSource(2);
        builder.setBusinessScene("poi_comment");
        InterfaceC520530KMu interfaceC520530KMu = (InterfaceC520530KMu) aLambdaS13S0300100_17.l1;
        Object obj5 = interfaceC520530KMu.getLogParams().get("enter_method");
        if ((obj5 instanceof String) && (str6 = (String) obj5) != null) {
            builder.setEnterMethod(str6);
        }
        Object obj6 = interfaceC520530KMu.getLogParams().get("comment_enter_from");
        if ((obj6 instanceof String) && (str5 = (String) obj6) != null) {
            builder.setCommentEnterFrom(str5);
        }
        Object obj7 = interfaceC520530KMu.getLogParams().get("comment_enter_method");
        if ((obj7 instanceof String) && (str4 = (String) obj7) != null) {
            builder.setCommentEnterMethod(str4);
        }
        iLocalLifeServiceLocalLifeService.openPoiImageEditingActivity(activity, builder.build());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0300100_17(long j, C737920SqJ c737920SqJ, InterfaceC738050SqW interfaceC738050SqW, InfiniEditTextPanelComponent infiniEditTextPanelComponent, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l0 = c737920SqJ;
        this.l1 = interfaceC738050SqW;
        this.l2 = infiniEditTextPanelComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0300100_17(long j, C737920SqJ c737920SqJ, TextStickerV2 textStickerV2, IEditDataDelegate iEditDataDelegate, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l1 = c737920SqJ;
        this.l2 = textStickerV2;
        this.l0 = iEditDataDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0300100_17(Activity activity, AVPublishInfo aVPublishInfo, InterfaceC520530KMu interfaceC520530KMu, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = aVPublishInfo;
        this.l1 = interfaceC520530KMu;
        this.j3 = j;
    }
}
