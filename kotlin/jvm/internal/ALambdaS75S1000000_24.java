package kotlin.jvm.internal;

import X.InterfaceC1050200dKJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ALambdaS75S1000000_24 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S1000000_24(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S1000000_24 aLambdaS75S1000000_24, Object obj) throws JSONException {
        JSONObject sendAppLog = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(sendAppLog, "$this$sendAppLog");
        sendAppLog.put("anchor_id", AccountProxyService.userService().getCurUserId());
        sendAppLog.put("entrance_type", aLambdaS75S1000000_24.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S1000000_24 aLambdaS75S1000000_24, Object obj) {
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getFakeId(), aLambdaS75S1000000_24.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS75S1000000_24 aLambdaS75S1000000_24, Object obj) {
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getFakeId(), aLambdaS75S1000000_24.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS75S1000000_24 aLambdaS75S1000000_24, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("function_name", aLambdaS75S1000000_24.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS75S1000000_24 aLambdaS75S1000000_24, Object it) {
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof InterfaceC1050200dKJ) && Intrinsics.areEqual(((InterfaceC1050200dKJ) it).LIZIZ().getCid(), aLambdaS75S1000000_24.s0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS75S1000000_24 aLambdaS75S1000000_24, Object it) {
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof InterfaceC1050200dKJ) && Intrinsics.areEqual(((InterfaceC1050200dKJ) it).LIZIZ().getFakeId(), aLambdaS75S1000000_24.s0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS75S1000000_24 aLambdaS75S1000000_24, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commit card_click_event error: from:");
        sb.append(aLambdaS75S1000000_24.s0);
        sb.append(", ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(4, "AlienCardTemplateModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS75S1000000_24 aLambdaS75S1000000_24, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commit dislike error: from:");
        sb.append(aLambdaS75S1000000_24.s0);
        sb.append(", ");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log(4, "AlienCardTemplateModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS75S1000000_24 aLambdaS75S1000000_24, Object obj) {
        IExternalContactService contactService;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (contactService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService()) != null) {
            return contactService.getUser(aLambdaS75S1000000_24.s0, "", "CloseFriends", true);
        }
        return null;
    }
}
