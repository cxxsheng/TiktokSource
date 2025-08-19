package kotlin.jvm.internal;

import X.C0LOV;
import X.C0LTH;
import X.C0MQQ;
import X.C19820912a4;
import X.C547220LRl;
import X.C551170Lcm;
import X.C551240Lct;
import X.C556930Lm4;
import X.C581130Mk0;
import X.C581230MkA;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ultra.config.style.DefaultTopNavigationStyle;
import com.ss.android.ugc.aweme.event.MusicEditStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.PFPMessageTipsState;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeListResponse;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.DataLoadStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListState;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public class ALambdaS64S1000000_13 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S1000000_13(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((C19820912a4) obj).LIZIZ, aLambdaS64S1000000_13.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        Schema schema = (Schema) obj;
        Intrinsics.checkNotNullParameter(schema, "schema");
        return new Pair(schema, aLambdaS64S1000000_13.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        Schema schema = (Schema) obj;
        Intrinsics.checkNotNullParameter(schema, "schema");
        return new Pair(schema, aLambdaS64S1000000_13.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        NameState setState = (NameState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS64S1000000_13.s0, setState.visible);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        ChatThemeListResponse it = (ChatThemeListResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<ChatTheme> list = it.getList();
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C547220LRl(list, aLambdaS64S1000000_13.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        C556930Lm4 it = (C556930Lm4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LJ(), aLambdaS64S1000000_13.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        C0MQQ setState = (C0MQQ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0MQQ.LIZ(setState, aLambdaS64S1000000_13.s0, null, false, DataLoadStatus.LOADING_FIRST_PAGE, 22);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS64S1000000_13.s0);
        creativeMobEvent.appendParam("enter_method", "privacy_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        AwemeService.LJIJI().LLIIIZ((Aweme) obj);
        EventBusWrapper.post(new C0LTH(aLambdaS64S1000000_13.s0, MusicEditStatus.REFRESH.getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        MentionState setState = (MentionState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(aLambdaS64S1000000_13.s0, setState.textSizeSp, setState.textColor, setState.show, setState.isSender);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        PFPMessageTipsState setState = (PFPMessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new PFPMessageTipsState(true, aLambdaS64S1000000_13.s0, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        PFPMessageTipsState setState = (PFPMessageTipsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new PFPMessageTipsState(true, aLambdaS64S1000000_13.s0, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        C551170Lcm style = (C551170Lcm) obj;
        Intrinsics.checkNotNullParameter(style, "$this$style");
        C551240Lct c551240Lct = C551240Lct.a;
        style.getClass();
        Intrinsics.checkNotNullParameter(c551240Lct, "<set-?>");
        style.LJFF = c551240Lct;
        style.LIZ(AFLambdaS367S0000000_13.get$arr$(72));
        style.LIZLLL = new DefaultTopNavigationStyle(aLambdaS64S1000000_13.s0, null, 2);
        List<? extends C0LOV> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0LOV() { // from class: X.0LOZ
            public final int c = R.layout.__res_0x7f0d0859;

            @Override // X.C0LOV
            public final int LJIJJ() {
                return this.c;
            }
        });
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        style.LJI = listListOf;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        MediaMixListState it = (MediaMixListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", it.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("direction", aLambdaS64S1000000_13.s0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_compilation_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder", "com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder$manyMixesInit$2$onScrollStateChanged$1", "invoke", "(Lcom/ss/android/ugc/aweme/profile/viewmodel/MediaMixListState;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        String str;
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        String str2 = aLambdaS64S1000000_13.s0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            String title = ((SingleChatAIMember) obj2).getTitle();
            if (title != null) {
                if (str2 == null) {
                    str = "";
                } else {
                    str = str2;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(title, str, false, 2, null)) {
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        MentionState setState = (MentionState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("回复了 ");
        sb.append(aLambdaS64S1000000_13.s0);
        return setState.copy(StringBuilderCache.release(sb), setState.textSizeSp, setState.textColor, setState.show, setState.isSender);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        NoticeState setState = (NoticeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C581130Mk0(new C581230MkA(aLambdaS64S1000000_13.s0, 0, (SystemContent.Key[]) null, (int[]) null, 30)), setState.isWallpaperSet, setState.belowInfo, setState.msg, setState.content, setState.smartAssistantTipsData, setState.groupNoticeData, setState.noticeViewMaxWidth);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS64S1000000_13 aLambdaS64S1000000_13, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        SmartChapterMobUtil smartChapterMobUtil = SmartChapterMobUtil.LIZ;
        creativeMobEvent.appendParam("total_cost", SmartChapterMobUtil.LIZIZ);
        creativeMobEvent.appendParam("client_cost", SmartChapterMobUtil.LIZJ);
        creativeMobEvent.appendParam("get_token_cost", SmartChapterMobUtil.LIZLLL);
        creativeMobEvent.appendParam("extract_frame_cost", SmartChapterMobUtil.LJ);
        creativeMobEvent.appendParam("extract_audio_cost", SmartChapterMobUtil.LJFF);
        creativeMobEvent.appendParam("upload_audio_tos_cost", SmartChapterMobUtil.LJI);
        creativeMobEvent.appendParam("upload_frame_tos_cost", SmartChapterMobUtil.LJII);
        creativeMobEvent.appendParam("upload_audio_tos_uri_cost", SmartChapterMobUtil.LJIIIIZZ);
        creativeMobEvent.appendParam("upload_frame_tos_uri_cost", SmartChapterMobUtil.LJIIIZ);
        creativeMobEvent.appendParam("pulling_cost", SmartChapterMobUtil.LJIIJ);
        creativeMobEvent.appendParam("retry_type", SmartChapterMobUtil.LJIIJJI.getValue());
        creativeMobEvent.appendParam("result_type", SmartChapterMobUtil.LJIIL.getValue());
        creativeMobEvent.appendParam("video_duration_ms", SmartChapterMobUtil.LJIILIIL);
        creativeMobEvent.appendParam("from_page", aLambdaS64S1000000_13.s0);
        return Unit.INSTANCE;
    }
}
